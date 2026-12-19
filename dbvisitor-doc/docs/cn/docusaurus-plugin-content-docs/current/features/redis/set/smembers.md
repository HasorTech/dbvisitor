---
id: smembers
sidebar_position: 10
title: SMEMBERS
description: "通过 dbVisitor 执行 Redis SMEMBERS，读取集合的全部元素。语法为 SMEMBERS key。结果集，ELEMENT 字段，STRING 类型。"
keywords: ["dbVisitor", "SMEMBERS", "Redis", "集合", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[SMEMBERS](https://redis.io/docs/latest/commands/smembers/)。
:::

读取集合的全部元素。

## 语法 {#syntax}

```text
SMEMBERS key
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 多行 | ELEMENT 字段，STRING 类型 |

## 示例 {#example}

```text
SADD demo:tags java jdbc
SMEMBERS demo:tags
```
