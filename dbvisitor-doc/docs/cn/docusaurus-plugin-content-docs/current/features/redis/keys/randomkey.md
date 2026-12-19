---
id: randomkey
sidebar_position: 20
title: RANDOMKEY
description: "通过 dbVisitor 执行 Redis RANDOMKEY，随机读取当前逻辑数据库中的一个键名。语法为 RANDOMKEY。结果集，KEY 字段，STRING 类型。"
keywords: ["dbVisitor", "RANDOMKEY", "Redis", "键管理", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[RANDOMKEY](https://redis.io/docs/latest/commands/randomkey/)。
:::

随机读取当前逻辑数据库中的一个键名。

## 语法 {#syntax}

```text
RANDOMKEY
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | KEY 字段，STRING 类型 |

## 示例 {#example}

```text
RANDOMKEY
```
