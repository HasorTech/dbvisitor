---
id: scard
sidebar_position: 2
title: SCARD
description: "通过 dbVisitor 执行 Redis SCARD，读取集合元素数量。语法为 SCARD key。结果集，RESULT 字段，LONG 类型。"
keywords: ["dbVisitor", "SCARD", "Redis", "集合", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[SCARD](https://redis.io/docs/latest/commands/scard/)。
:::

读取集合元素数量。

## 语法 {#syntax}

```text
SCARD key
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，LONG 类型 |

## 示例 {#example}

```text
SADD demo:tags java jdbc
SCARD demo:tags
```
