---
id: rpushx
sidebar_position: 18
title: RPUSHX
description: "通过 dbVisitor 执行 Redis RPUSHX，仅在列表存在时从右端插入。语法为 RPUSHX key element [element ...]。更新计数，PUSH 操作后列表的长度。"
keywords: ["dbVisitor", "RPUSHX", "Redis", "列表", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[RPUSHX](https://redis.io/docs/latest/commands/rpushx/)。
:::

仅在列表存在时从右端插入。

## 语法 {#syntax}

```text
RPUSHX key element [element ...]
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | PUSH 操作后列表的长度。 |

## 示例 {#example}

```text
RPUSH demo:queue first
RPUSHX demo:queue second
```
