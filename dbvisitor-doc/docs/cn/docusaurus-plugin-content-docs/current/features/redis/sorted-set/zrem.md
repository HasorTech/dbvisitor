---
id: zrem
sidebar_position: 26
title: ZREM
description: "通过 dbVisitor 执行 Redis ZREM，删除指定成员。语法为 ZREM key member [member ...]。更新计数，从有序集合中移除的成员数量，不包括不存在的成员。"
keywords: ["dbVisitor", "ZREM", "Redis", "有序集合", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[ZREM](https://redis.io/docs/latest/commands/zrem/)。
:::

删除指定成员。

## 语法 {#syntax}

```text
ZREM key member [member ...]
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 从有序集合中移除的成员数量，不包括不存在的成员。 |

## 示例 {#example}

```text
ZADD demo:ranking 10 alice 20 bob
ZREM demo:ranking alice
```
