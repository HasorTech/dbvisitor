---
id: srandmember
sidebar_position: 13
title: SRANDMEMBER
description: "通过 dbVisitor 执行 Redis SRANDMEMBER，随机读取集合元素，不删除数据。语法为 SRANDMEMBER key [count]。结果集，ELEMENT 字段，STRING 类型。"
keywords: ["dbVisitor", "SRANDMEMBER", "Redis", "集合", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[SRANDMEMBER](https://redis.io/docs/latest/commands/srandmember/)。
:::

随机读取集合元素，不删除数据。

## 语法 {#syntax}

```text
SRANDMEMBER key [count]
```

正数 `count` 返回不重复元素；负数允许重复；省略时读取一个。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 多行 | ELEMENT 字段，STRING 类型 |

## 示例 {#example}

```text
SADD demo:tags java jdbc
SRANDMEMBER demo:tags 2
```
