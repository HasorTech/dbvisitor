---
id: object-refcount
sidebar_position: 16
title: OBJECT REFCOUNT
description: "通过 dbVisitor 执行 Redis OBJECT REFCOUNT，查看键值对象的引用计数。语法为 OBJECT REFCOUNT key。结果集，RESULT 字段，LONG 类型。"
keywords: ["dbVisitor", "OBJECT REFCOUNT", "Redis", "键管理", "结果集", "JDBC", "OBJECT"]
---

:::info[说明]
官方文档：[OBJECT REFCOUNT](https://redis.io/docs/latest/commands/object-refcount/)。
:::

查看键值对象的引用计数。

## 语法 {#syntax}

```text
OBJECT REFCOUNT key
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，LONG 类型 |

## 示例 {#example}

```text
SET demo:message hello
OBJECT REFCOUNT demo:message
```
