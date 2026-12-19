---
id: object-encoding
sidebar_position: 13
title: OBJECT ENCODING
description: "通过 dbVisitor 执行 Redis OBJECT ENCODING，查看键值的内部编码名称。语法为 OBJECT ENCODING key。结果集，RESULT 字段，STRING 类型。"
keywords: ["dbVisitor", "OBJECT ENCODING", "Redis", "键管理", "结果集", "JDBC", "OBJECT"]
---

:::info[说明]
官方文档：[OBJECT ENCODING](https://redis.io/docs/latest/commands/object-encoding/)。
:::

查看键值的内部编码名称。

## 语法 {#syntax}

```text
OBJECT ENCODING key
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，STRING 类型 |

## 示例 {#example}

```text
SET demo:message hello
OBJECT ENCODING demo:message
```
