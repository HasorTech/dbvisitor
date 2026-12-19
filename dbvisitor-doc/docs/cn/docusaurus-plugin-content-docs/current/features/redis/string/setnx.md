---
id: setnx
sidebar_position: 17
title: SETNX
description: "通过 dbVisitor 执行 Redis SETNX，仅在键不存在时写入字符串。语法为 SETNX key value。更新计数，如果键被设置，则为 1，否则为 0。"
keywords: ["dbVisitor", "SETNX", "Redis", "字符串", "更新计数", "JDBC", "EX"]
---

:::info[说明]
官方文档：[SETNX](https://redis.io/docs/latest/commands/setnx/)。
:::

仅在键不存在时写入字符串。

## 语法 {#syntax}

```text
SETNX key value
```

也可用 [SET](set.md) 的 `EX`、`PX` 或 `NX` 选项表达。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 如果键被设置，则为 1，否则为 0 |

## 示例 {#example}

```text
SETNX demo:new-message hello
```
