---
id: hsetnx
sidebar_position: 17
title: HSETNX
description: "通过 dbVisitor 执行 Redis HSETNX，仅在字段不存在时写入。语法为 HSETNX key field value。更新计数，如果该字段已存在，则返回 0；否则，如果创建了一个新字段，则返回 1。"
keywords: ["dbVisitor", "HSETNX", "Redis", "哈希表", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[HSETNX](https://redis.io/docs/latest/commands/hsetnx/)。
:::

仅在字段不存在时写入。

## 语法 {#syntax}

```text
HSETNX key field value
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 如果该字段已存在，则返回 0；否则，如果创建了一个新字段，则返回 1。 |

## 示例 {#example}

```text
HSETNX demo:user name mali
```
