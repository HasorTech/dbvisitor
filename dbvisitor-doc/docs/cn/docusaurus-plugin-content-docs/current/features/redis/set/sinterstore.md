---
id: sinterstore
sidebar_position: 7
title: SINTERSTORE
description: "通过 dbVisitor 执行 Redis SINTERSTORE，将集合交集保存到目标键。语法为 SINTERSTORE destination key [key ...]。更新计数，结果集合中的元素数量。"
keywords: ["dbVisitor", "SINTERSTORE", "Redis", "集合", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[SINTERSTORE](https://redis.io/docs/latest/commands/sinterstore/)。
:::

将集合交集保存到目标键。

## 语法 {#syntax}

```text
SINTERSTORE destination key [key ...]
```

`destination` 会被结果覆盖，结果为空时移除目标键。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 结果集合中的元素数量。 |

## 示例 {#example}

```text
SADD demo:tags java jdbc
SADD demo:other java
SINTERSTORE demo:common demo:tags demo:other
```
