---
id: decr
sidebar_position: 5
title: DECR
description: "通过 dbVisitor 执行 Redis DECR，将整数值减一；键不存在时从零开始。语法为 DECR key。结果集，VALUE 字段，LONG 类型。"
keywords: ["dbVisitor", "DECR", "Redis", "字符串", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[DECR](https://redis.io/docs/latest/commands/decr/)。
:::

将整数值减一；键不存在时从零开始。

## 语法 {#syntax}

```text
DECR key
```

值和增减量必须是有符号 64 位整数；内容不是整数或结果溢出时报错。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | VALUE 字段，LONG 类型 |

## 示例 {#example}

```text
SET demo:counter 10
DECR demo:counter
```
