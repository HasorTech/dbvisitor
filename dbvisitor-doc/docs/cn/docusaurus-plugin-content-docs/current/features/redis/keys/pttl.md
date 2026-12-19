---
id: pttl
sidebar_position: 19
title: PTTL
description: "通过 dbVisitor 执行 Redis PTTL，读取键剩余存活毫秒数。语法为 PTTL key。结果集，RESULT 字段，LONG 类型。"
keywords: ["dbVisitor", "PTTL", "Redis", "键管理", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[PTTL](https://redis.io/docs/latest/commands/pttl/)。
:::

读取键剩余存活毫秒数。

## 语法 {#syntax}

```text
PTTL key
```

`-1` 表示没有过期时间，`-2` 表示键不存在。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，LONG 类型 |

## 示例 {#example}

```text
SET demo:message hello PX 60000
PTTL demo:message
```
