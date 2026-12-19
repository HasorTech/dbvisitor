---
id: dynamic_table
sidebar_position: 2.5
title: 动态表名
description: "使用 @Table 或 XML 配置动态表名，让 BaseMapper 和 Lambda 按租户或分片选择数据表。"
keywords: ["dbVisitor", "动态表名", "对象映射", "Order", "orders_7", "按租户选表", "表达式能读取什么"]
---

# 动态表名

如果每个租户都有一张订单表，可以用同一个 `Order` 实体访问 `orders_7`、`orders_8` 等表。BaseMapper 和 Lambda 在生成 SQL 时计算实际表名。

## 按租户选表 {#select-a-table-by-tenant}

在 `@Table` 中用 `dynamicTable` 指定表名表达式。

```java
@Table(dynamicTable = "orders_${context.tenantId}")
public class Order {
    // 省略字段和访问方法
}
```

通过 `Options` 提供当前租户编号。下面的查询访问 `orders_7`。

```java
Configuration config = new Configuration();
config.getOptions().dynamicTableArgSource(() ->
        new MapSqlArgSource(Map.of("tenantId", 7)));

List<Order> orders = config.newLambda(dataSource).query(Order.class).queryForList();
```

实际应用中，把 `7` 换成获取当前租户编号的方法。每次构建命令时都会调用参数源。

## 固定表名，切换 Schema {#switch-schemas-with-a-fixed-table-name}

如果每个租户的表都叫 `orders`，只需让 Schema 随租户变化。租户 7 访问 `tenant_7.orders`。

```java
@Table(table = "orders", dynamicSchema = "tenant_${context.tenantId}")
```

XML 中的等价配置如下。

```xml
<entity type="com.example.Order" table="orders" dynamicSchema="tenant_${context.tenantId}"/>
```

`dynamicCatalog`、`dynamicSchema` 和 `dynamicTable` 可独立使用。同一部分只能选择静态名称或动态表达式，例如 `table` 和 `dynamicTable` 不能同时指定。

## 表达式能读取什么 {#expression-variables}

| 表达式 | 含义 |
| --- | --- |
| `context.tenantId` | 参数源提供的租户编号 |
| `context.command == 'SELECT'` | 判断是否为查询。命令名为 `SELECT`、`INSERT`、`UPDATE` 或 `DELETE` |
| `this.name` | 当前单个实体的 `name` 属性或 Map 中的同名值 |

没有传入实体或一次插入多行时，`this` 为 `null`。批量插入请先按目标表分组，再用 `context` 选表。

每个表达式只能生成一个名称。使用 `${...}` 计算名称，`#{...}` 绑定参数不能用作表名。
