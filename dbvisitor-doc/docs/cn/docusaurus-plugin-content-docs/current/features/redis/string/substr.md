---
id: substr
sidebar_position: 20
title: SUBSTR
description: "通过 dbVisitor 执行 Redis SUBSTR，按字节位置读取字符串片段，是 GETRANGE 的旧名称。语法为 SUBSTR key start end。结果集，VALUE 字段，STRING 类型。"
keywords: ["dbVisitor", "SUBSTR", "Redis", "字符串", "结果集", "JDBC", "GETRANGE"]
---

:::info[说明]
官方文档：[SUBSTR](https://redis.io/docs/latest/commands/substr/)。
:::

按字节位置读取字符串片段，是 GETRANGE 的旧名称。

## 语法 {#syntax}

```text
SUBSTR key start end
```

下标从 0 开始，结束位置包含在范围内；负数从末尾计数，`-1` 表示最后一个字节。

新代码使用 [GETRANGE](getrange.md)。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 1 | VALUE 字段，STRING 类型 |

## 示例 {#example}

```text
SET demo:message hello
SUBSTR demo:message 0 3
```
