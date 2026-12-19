---
id: zscore
sidebar_position: 17
title: ZSCORE
description: "通过 dbVisitor 执行 Redis ZSCORE，读取一个成员的分数。语法为 ZSCORE key member。结果集，SCORE 字段，DOUBLE 类型。"
keywords: ["dbVisitor", "ZSCORE", "Redis", "有序集合", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[ZSCORE](https://redis.io/docs/latest/commands/zscore/)。
:::

读取一个成员的分数。

## 语法 {#syntax}

```text
ZSCORE key member
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | SCORE 字段，DOUBLE 类型 |

## 示例 {#example}

```text
ZADD demo:ranking 10 alice
ZSCORE demo:ranking alice
```
