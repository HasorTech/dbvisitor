---
id: hvals
sidebar_position: 24
title: HVALS
description: "通过 dbVisitor 执行 Redis HVALS，读取全部字段值。语法为 HVALS key。结果集，VALUE 字段，STRING 类型。"
keywords: ["dbVisitor", "HVALS", "Redis", "哈希表", "结果集", "JDBC", "HGETALL"]
---

:::info[说明]
官方文档：[HVALS](https://redis.io/docs/latest/commands/hvals/)。
:::

读取全部字段值。

## 语法 {#syntax}

```text
HVALS key
```

结果不保证字段顺序；需要字段和值对应时使用 HGETALL，不要分别读取 HKEYS、HVALS 再按下标配对。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 多行 | VALUE 字段，STRING 类型 |

## 示例 {#example}

```text
HSET demo:user name mali age 18
HVALS demo:user
```
