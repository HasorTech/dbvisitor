---
id: del
sidebar_position: 2
title: DEL
description: "通过 dbVisitor 执行 Redis DEL，删除一个或多个键。语法为 DEL key [key ...]。更新计数，如果移除一个或多个键，则为大于0的整数；如果指定的键都不存在，则为 0。"
keywords: ["dbVisitor", "DEL", "Redis", "键管理", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[DEL](https://redis.io/docs/latest/commands/del/)。
:::

删除一个或多个键。

## 语法 {#syntax}

```text
DEL key [key ...]
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 如果移除一个或多个键，则为大于0的整数；如果指定的键都不存在，则为 0 |

## 示例 {#example}

```text
SET demo:message hello
DEL demo:message
```
