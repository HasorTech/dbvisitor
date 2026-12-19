---
id: ping
sidebar_position: 4
title: PING
description: "通过 dbVisitor 执行 Redis PING，检查连接，可回显指定文本。语法为 PING [message]。结果集，RESULT 字段，STRING 类型。"
keywords: ["dbVisitor", "PING", "Redis", "服务器管理", "结果集", "JDBC", "PONG"]
---

:::info[说明]
官方文档：[PING](https://redis.io/docs/latest/commands/ping/)。
:::

检查连接，可回显指定文本。

## 语法 {#syntax}

```text
PING [message]
```

不带参数时返回 `PONG`，带参数时返回该文本。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，STRING 类型 |

## 示例 {#example}

```text
PING
PING hello
```
