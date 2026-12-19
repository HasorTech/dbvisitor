---
id: inject
sidebar_position: 4
title: 6.3 SQL 文本替换
description: "在 dbVisitor 中用 PreparedStatement 绑定查询值，将动态表名、列名和排序选项映射为白名单中的 SQL 片段，避免直接拼接用户输入引发 SQL 注入。"
keywords: ["dbVisitor", "PreparedStatement", "OGNL", "ORDER BY", "SQL 文本替换", "参数绑定", "白名单", "SQL 注入"]
---

<span id="sql-text-substitution" />

# 6.3 SQL 文本替换

:::warning[请注意]
`${...}` 是直接文本替换，不是 PreparedStatement 参数绑定。用于表名、列名或排序时，应由应用白名单映射到固定 SQL 片段，不能直接接收用户输入。
:::

下面的查询把用户 ID 作为[命名参数](./named.md)绑定。排序选项只允许选择应用预先定义的两种顺序。

```text title='例如：通过白名单选择排序片段'
select * from users where id > #{id} order by ${order}
```

## 基本用法 {#basic-usage}

```java
String sortKey = "name";
String order = "name".equals(sortKey) ? "name desc" : "id asc";
Map<String, Object> args = CollectionUtils.asMap(
        "id", 2,
        "order", order
);
jdbcTemplate.queryForList("select * from users where id > #{id} order by ${order}", args);
```

`sortKey` 为 `name` 时按姓名降序，其他值都按 ID 升序。使用构造器 API 时，也可以通过 [LambdaTemplate 排序](../core/lambda/order_by.md#multiple-columns)直接指定实体属性。

## 常见场景 {#common-scenarios}

`${...}` 适用于 SQL 结构本身需要动态变化的场景，例如：

```text title='动态表名'
select * from ${tableName} where id = #{id}
```

```text title='动态列名'
select ${columns} from users where id = #{id}
```

```text title='动态排序'
select * from users order by ${orderBy}
```

## 与 `#{...}` 的区别 {#binding-vs-substitution}

| 写法 | 行为 | 安全性 |
|------|------|--------|
| `#{...}` | 生成 `?` 占位符，通过 PreparedStatement 绑定参数值 | 值与 SQL 结构分离；SQL 模板和 OGNL 表达式本身仍须由应用控制 |
| `${...}` | 通过 OGNL 求值后将结果直接拼入 SQL 字符串 | **不安全**，存在 SQL 注入风险 |

:::tip[原则]
优先使用 `#{...}`，只在 SQL 结构（表名、列名、排序等）需要动态变化时才使用 `${...}`。
:::
