---
id: zremrangebyscore
sidebar_position: 29
title: ZREMRANGEBYSCORE
description: "通过 dbVisitor 执行 Redis ZREMRANGEBYSCORE，删除分数范围内的成员。语法为 ZREMRANGEBYSCORE key min max。更新计数，从有序集合中移除的成员数量，不包括不存在的成员。"
keywords: ["dbVisitor", "ZREMRANGEBYSCORE", "Redis", "有序集合", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[ZREMRANGEBYSCORE](https://redis.io/docs/latest/commands/zremrangebyscore/)。
:::

删除分数范围内的成员。

## 语法 {#syntax}

```text
ZREMRANGEBYSCORE key min max
```

数值边界默认包含端点，`(10` 表示不含 10；`-inf/+inf` 表示无下界/无上界。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 从有序集合中移除的成员数量，不包括不存在的成员。 |

## 示例 {#example}

```text
ZADD demo:ranking 10 alice 20 bob
ZREMRANGEBYSCORE demo:ranking 0 10
```
