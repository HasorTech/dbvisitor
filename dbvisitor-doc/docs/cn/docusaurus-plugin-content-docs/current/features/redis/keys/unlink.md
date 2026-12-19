---
id: unlink
sidebar_position: 3
title: UNLINK
description: "通过 dbVisitor 执行 Redis UNLINK，删除键，将内存回收交给后台处理。语法为 UNLINK key [key ...]。更新计数，实际移除的键数量。"
keywords: ["dbVisitor", "UNLINK", "Redis", "键管理", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[UNLINK](https://redis.io/docs/latest/commands/unlink/)。
:::

删除键，将内存回收交给后台处理。

## 语法 {#syntax}

```text
UNLINK key [key ...]
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 实际移除的键数量。 |

## 示例 {#example}

```text
SET demo:message hello
UNLINK demo:message
```
