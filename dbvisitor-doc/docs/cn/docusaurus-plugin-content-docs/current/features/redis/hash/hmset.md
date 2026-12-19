---
id: hmset
sidebar_position: 16
title: HMSET
description: "通过 dbVisitor 执行 Redis HMSET，一次写入多个字段值。语法为 HMSET key field value [field value ...]。更新计数，写入的不同字段数量，包括被覆盖的字段。"
keywords: ["dbVisitor", "HMSET", "Redis", "哈希表", "更新计数", "JDBC", "HSET"]
---

:::info[说明]
官方文档：[HMSET](https://redis.io/docs/latest/commands/hmset/)。
:::

一次写入多个字段值。

## 语法 {#syntax}

```text
HMSET key field value [field value ...]
```

新代码可使用 [HSET](hset.md) 写入多个字段；HSET 的更新计数仅统计新增字段。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 写入的不同字段数量，包括被覆盖的字段。 |

## 示例 {#example}

```text
HMSET demo:user name mali age 18
```
