---
id: hincrby
sidebar_position: 11
title: HINCRBY
description: "通过 dbVisitor 执行 Redis HINCRBY，按指定整数增加字段值。语法为 HINCRBY key field increment。结果集，VALUE 字段，LONG 类型。"
keywords: ["dbVisitor", "HINCRBY", "Redis", "哈希表", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[HINCRBY](https://redis.io/docs/latest/commands/hincrby/)。
:::

按指定整数增加字段值。

## 语法 {#syntax}

```text
HINCRBY key field increment
```

`increment` 是有符号 64 位整数；字段不存在时从 0 开始。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | VALUE 字段，LONG 类型 |

## 示例 {#example}

```text
HSET demo:user age 18
HINCRBY demo:user age 1
```
