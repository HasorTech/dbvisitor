---
id: hlen
sidebar_position: 13
title: HLEN
description: "通过 dbVisitor 执行 Redis HLEN，读取字段数量。语法为 HLEN key。结果集，RESULT 字段，LONG 类型。"
keywords: ["dbVisitor", "HLEN", "Redis", "哈希表", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[HLEN](https://redis.io/docs/latest/commands/hlen/)。
:::

读取字段数量。

## 语法 {#syntax}

```text
HLEN key
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，LONG 类型 |

## 示例 {#example}

```text
HSET demo:user name mali age 18
HLEN demo:user
```
