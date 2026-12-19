---
id: renamenx
sidebar_position: 22
title: RENAMENX
description: "通过 dbVisitor 执行 Redis RENAMENX，仅在目标键不存在时重命名。语法为 RENAMENX key newkey。更新计数，1 表示键已重命名，0 表示目标键已存在."
keywords: ["dbVisitor", "RENAMENX", "Redis", "键管理", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[RENAMENX](https://redis.io/docs/latest/commands/renamenx/)。
:::

仅在目标键不存在时重命名。

## 语法 {#syntax}

```text
RENAMENX key newkey
```

源键不存在时报错。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 1 表示键已重命名，0 表示目标键已存在. |

## 示例 {#example}

```text
SET demo:original hello
RENAMENX demo:original demo:new-name
```
