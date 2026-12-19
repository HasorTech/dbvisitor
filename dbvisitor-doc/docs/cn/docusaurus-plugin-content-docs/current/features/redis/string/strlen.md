---
id: strlen
sidebar_position: 19
title: STRLEN
description: "通过 dbVisitor 执行 Redis STRLEN，读取字符串的字节长度。语法为 STRLEN key。结果集，RESULT 字段，LONG 类型。"
keywords: ["dbVisitor", "STRLEN", "Redis", "字符串", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[STRLEN](https://redis.io/docs/latest/commands/strlen/)。
:::

读取字符串的字节长度。

## 语法 {#syntax}

```text
STRLEN key
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，LONG 类型 |

## 示例 {#example}

```text
SET demo:message hello
STRLEN demo:message
```
