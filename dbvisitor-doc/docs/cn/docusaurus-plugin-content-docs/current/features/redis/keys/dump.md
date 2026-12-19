---
id: dump
sidebar_position: 4
title: DUMP
description: "通过 dbVisitor 执行 Redis DUMP，读取键值的 Redis 序列化数据。语法为 DUMP key。结果集，VALUE 字段，BYTES 类型。"
keywords: ["dbVisitor", "DUMP", "Redis", "键管理", "结果集", "JDBC", "ResultSet"]
---

:::info[说明]
官方文档：[DUMP](https://redis.io/docs/latest/commands/dump/)。
:::

读取键值的 Redis 序列化数据。

## 语法 {#syntax}

```text
DUMP key
```

`VALUE` 是二进制 `byte[]`，不是 GET 返回的文本；使用 `ResultSet.getBytes("VALUE")` 读取。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | VALUE 字段，BYTES 类型 |

## 示例 {#example}

```text
SET demo:message hello
DUMP demo:message
```
