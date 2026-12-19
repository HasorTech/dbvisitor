---
id: setrange
sidebar_position: 18
title: SETRANGE
description: "通过 dbVisitor 执行 Redis SETRANGE，从指定字节位置开始覆盖字符串。语法为 SETRANGE key offset value。更新计数，命令修改后字符串的长度。"
keywords: ["dbVisitor", "SETRANGE", "Redis", "字符串", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[SETRANGE](https://redis.io/docs/latest/commands/setrange/)。
:::

从指定字节位置开始覆盖字符串。

## 语法 {#syntax}

```text
SETRANGE key offset value
```

`offset` 从 0 开始且不能为负；超过原长度时，中间补零字节。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 命令修改后字符串的长度。 |

## 示例 {#example}

```text
SET demo:message hello
SETRANGE demo:message 1 a
```
