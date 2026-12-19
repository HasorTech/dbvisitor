---
id: zcount
sidebar_position: 9
title: ZCOUNT
description: "通过 dbVisitor 执行 Redis ZCOUNT，按分数范围统计成员数量。语法为 ZCOUNT key min max。结果集，RESULT 字段，LONG 类型。"
keywords: ["dbVisitor", "ZCOUNT", "Redis", "有序集合", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[ZCOUNT](https://redis.io/docs/latest/commands/zcount/)。
:::

按分数范围统计成员数量。

## 语法 {#syntax}

```text
ZCOUNT key min max
```

数值边界默认包含端点，`(10` 表示不含 10；`-inf/+inf` 表示无下界/无上界。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，LONG 类型 |

## 示例 {#example}

```text
ZADD demo:ranking 10 alice 20 bob
ZCOUNT demo:ranking 10 20
```
