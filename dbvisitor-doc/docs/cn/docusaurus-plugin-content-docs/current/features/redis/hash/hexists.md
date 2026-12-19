---
id: hexists
sidebar_position: 2
title: HEXISTS
description: "通过 dbVisitor 执行 Redis HEXISTS，判断字段是否存在。语法为 HEXISTS key field。结果集，RESULT 字段，BOOLEAN 类型。"
keywords: ["dbVisitor", "HEXISTS", "Redis", "哈希表", "结果集", "JDBC"]
---

:::info[说明]
官方文档：[HEXISTS](https://redis.io/docs/latest/commands/hexists/)。
:::

判断字段是否存在。

## 语法 {#syntax}

```text
HEXISTS key field
```

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | RESULT 字段，BOOLEAN 类型 |

## 示例 {#example}

```text
HSET demo:user name mali
HEXISTS demo:user name
```
