---
id: hset
sidebar_position: 15
title: HSET
description: "通过 dbVisitor 执行 Redis HSET，新增或覆盖字段值。语法为 HSET key field value [field value ...]。更新计数，添加的字段数量。"
keywords: ["dbVisitor", "HSET", "Redis", "哈希表", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[HSET](https://redis.io/docs/latest/commands/hset/)。
:::

新增或覆盖字段值。

## 语法 {#syntax}

```text
HSET key field value [field value ...]
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 添加的字段数量。 |

## 示例 {#example}

```text
HSET demo:user name mali age 18
```
