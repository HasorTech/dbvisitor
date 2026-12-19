---
id: sunion
sidebar_position: 16
title: SUNION
description: "通过 dbVisitor 执行 Redis SUNION，读取多个集合的并集。语法为 SUNION key [key ...]。结果集，ELEMENT 字段，STRING 类型。"
keywords: ["dbVisitor", "SUNION", "Redis", "集合", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[SUNION](https://redis.io/docs/latest/commands/sunion/)。
:::

读取多个集合的并集。

## 语法 {#syntax}

```text
SUNION key [key ...]
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 多行 | ELEMENT 字段，STRING 类型 |

## 示例 {#example}

```text
SADD demo:tags java jdbc
SADD demo:other rust
SUNION demo:tags demo:other
```
