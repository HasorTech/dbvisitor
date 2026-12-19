---
id: llen
sidebar_position: 13
title: LLEN
description: "通过 dbVisitor 执行 Redis LLEN，读取列表长度。语法为 LLEN key。结果集，RESULT 字段，LONG 类型。"
keywords: ["dbVisitor", "LLEN", "Redis", "列表", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[LLEN](https://redis.io/docs/latest/commands/llen/)。
:::

读取列表长度。

## 语法 {#syntax}

```text
LLEN key
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，LONG 类型 |

## 示例 {#example}

```text
RPUSH demo:queue first second
LLEN demo:queue
```
