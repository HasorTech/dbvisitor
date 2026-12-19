---
id: hexpiretime
sidebar_position: 5
title: HEXPIRETIME
description: "通过 dbVisitor 执行 Redis HEXPIRETIME，读取字段的秒级过期时间戳。结果集，RESULT 字段，LONG 类型。"
keywords: ["dbVisitor", "HEXPIRETIME", "Redis", "哈希表", "结果集", "JDBC", "RESULT"]
---

:::info[说明]
官方文档：[HEXPIRETIME](https://redis.io/docs/latest/commands/hexpiretime/)。
:::

读取字段的秒级过期时间戳。

## 语法 {#syntax}

```text
HEXPIRETIME key FIELDS numfields field [field ...]
```

需要 Redis 7.4+。`numfields` 与后续字段个数一致；每个字段按参数顺序返回一行 `RESULT`。

`-1` 表示没有过期时间，`-2` 表示字段不存在。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 多行 | RESULT 字段，LONG 类型 |

## 示例 {#example}

```text
HSET demo:user name mali
HEXPIRE demo:user 60 FIELDS 1 name
HEXPIRETIME demo:user FIELDS 1 name
```
