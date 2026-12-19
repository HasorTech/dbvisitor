---
id: hstrlen
sidebar_position: 23
title: HSTRLEN
description: "通过 dbVisitor 执行 Redis HSTRLEN，读取字段值的字节长度。语法为 HSTRLEN key field。结果集，RESULT 字段，LONG 类型。"
keywords: ["dbVisitor", "HSTRLEN", "Redis", "哈希表", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[HSTRLEN](https://redis.io/docs/latest/commands/hstrlen/)。
:::

读取字段值的字节长度。

## 语法 {#syntax}

```text
HSTRLEN key field
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，LONG 类型 |

## 示例 {#example}

```text
HSET demo:user name mali
HSTRLEN demo:user name
```
