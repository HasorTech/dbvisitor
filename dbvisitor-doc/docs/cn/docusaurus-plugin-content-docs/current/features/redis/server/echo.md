---
id: echo
sidebar_position: 5
title: ECHO
description: "通过 dbVisitor 执行 Redis ECHO，回显指定文本。语法为 ECHO message。结果集，RESULT 字段，STRING 类型。"
keywords: ["dbVisitor", "ECHO", "Redis", "服务器管理", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[ECHO](https://redis.io/docs/latest/commands/echo/)。
:::

回显指定文本。

## 语法 {#syntax}

```text
ECHO message
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，STRING 类型 |

## 示例 {#example}

```text
ECHO hello
```
