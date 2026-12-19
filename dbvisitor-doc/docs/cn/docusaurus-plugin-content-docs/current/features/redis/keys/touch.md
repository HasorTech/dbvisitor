---
id: touch
sidebar_position: 24
title: TOUCH
description: "通过 dbVisitor 执行 Redis TOUCH，更新键的最近访问记录。语法为 TOUCH key [key ...]。更新计数，被 TOUCH 的键的数量。"
keywords: ["dbVisitor", "TOUCH", "Redis", "键管理", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[TOUCH](https://redis.io/docs/latest/commands/touch/)。
:::

更新键的最近访问记录。

## 语法 {#syntax}

```text
TOUCH key [key ...]
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 被 TOUCH 的键的数量。 |

## 示例 {#example}

```text
SET demo:message hello
TOUCH demo:message
```
