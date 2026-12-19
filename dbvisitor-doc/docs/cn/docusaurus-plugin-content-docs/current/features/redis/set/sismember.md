---
id: sismember
sidebar_position: 8
title: SISMEMBER
description: "通过 dbVisitor 执行 Redis SISMEMBER，判断一个元素是否属于集合。语法为 SISMEMBER key member。结果集，RESULT 字段，LONG 类型。"
keywords: ["dbVisitor", "SISMEMBER", "Redis", "集合", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[SISMEMBER](https://redis.io/docs/latest/commands/sismember/)。
:::

判断一个元素是否属于集合。

## 语法 {#syntax}

```text
SISMEMBER key member
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，LONG 类型 |

## 示例 {#example}

```text
SADD demo:tags java jdbc
SISMEMBER demo:tags java
```
