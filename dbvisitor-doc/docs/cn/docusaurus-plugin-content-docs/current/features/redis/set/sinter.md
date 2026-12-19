---
id: sinter
sidebar_position: 5
title: SINTER
description: "通过 dbVisitor 执行 Redis SINTER，读取多个集合共有的元素。语法为 SINTER key [key ...]。结果集，ELEMENT 字段，STRING 类型。"
keywords: ["dbVisitor", "SINTER", "Redis", "集合", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[SINTER](https://redis.io/docs/latest/commands/sinter/)。
:::

读取多个集合共有的元素。

## 语法 {#syntax}

```text
SINTER key [key ...]
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 多行 | ELEMENT 字段，STRING 类型 |

## 示例 {#example}

```text
SADD demo:tags java jdbc
SADD demo:other java
SINTER demo:tags demo:other
```
