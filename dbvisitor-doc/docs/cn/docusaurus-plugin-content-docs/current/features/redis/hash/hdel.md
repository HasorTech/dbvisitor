---
id: hdel
sidebar_position: 1
title: HDEL
description: "通过 dbVisitor 执行 Redis HDEL，删除散列中的字段。语法为 HDEL key field [field ...]。"
keywords: ["dbVisitor", "HDEL", "Redis", "哈希表", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[HDEL](https://redis.io/docs/latest/commands/hdel/)。
:::

删除散列中的字段。

## 语法 {#syntax}

```text
HDEL key field [field ...]
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 从散列中删除的字段数，不包括指定但不存在的字段。如果key不存在，则将其作为空散列处理，此命令返回 0 |

## 示例 {#example}

```text
HSET demo:user name mali age 18
HDEL demo:user age
```
