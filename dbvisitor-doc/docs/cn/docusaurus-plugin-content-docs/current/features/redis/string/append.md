---
id: append
sidebar_position: 7
title: APPEND
description: "通过 dbVisitor 执行 Redis APPEND，在字符串末尾追加文本。语法为 APPEND key value。结果集，RESULT 字段，LONG 类型。"
keywords: ["dbVisitor", "APPEND", "Redis", "字符串", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[APPEND](https://redis.io/docs/latest/commands/append/)。
:::

在字符串末尾追加文本。

## 语法 {#syntax}

```text
APPEND key value
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，LONG 类型 |

## 示例 {#example}

```text
SET demo:message hello
APPEND demo:message world
```
