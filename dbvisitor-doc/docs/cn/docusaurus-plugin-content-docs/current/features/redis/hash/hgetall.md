---
id: hgetall
sidebar_position: 10
title: HGETALL
description: "通过 dbVisitor 执行 Redis HGETALL，读取散列的全部字段和值。语法为 HGETALL key。结果集，FIELD 字段，STRING 类型, VALUE 字段，STRING 类型。"
keywords: ["dbVisitor", "HGETALL", "Redis", "哈希表", "结果集", "JDBC", "HKEYS"]
---

:::info[说明]
官方文档：[HGETALL](https://redis.io/docs/latest/commands/hgetall/)。
:::

读取散列的全部字段和值。

## 语法 {#syntax}

```text
HGETALL key
```

结果不保证字段顺序；需要字段和值对应时使用 HGETALL，不要分别读取 HKEYS、HVALS 再按下标配对。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 多行 | FIELD 字段，STRING 类型<br/>VALUE 字段，STRING 类型 |

## 示例 {#example}

```text
HSET demo:user name mali age 18
HGETALL demo:user
```
