---
id: sscan
sidebar_position: 15
title: SSCAN
description: "通过 dbVisitor 执行 Redis SSCAN，按游标读取一批集合元素。结果集，CURSOR 字段，STRING 类型, ELEMENT 字段，STRING 类型。"
keywords: ["dbVisitor", "SSCAN", "Redis", "集合", "结果集", "JDBC", "MATCH"]
---

:::info[说明]
官方文档：[SSCAN](https://redis.io/docs/latest/commands/sscan/)。
:::

按游标读取一批集合元素。

## 语法 {#syntax}

```text
SSCAN key cursor [MATCH pattern] [COUNT count]
```

首次 `cursor` 传 `0`；`MATCH` 过滤成员，`COUNT` 是扫描工作量提示，不是固定页大小。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 多行 | CURSOR 字段，STRING 类型<br/>ELEMENT 字段，STRING 类型 |

:::caution[注意]
当前游标附在每条结果行上，空批次无法读取后续游标。需要保证完整遍历时使用 Redis 客户端；不要把空批次当作遍历完成。
:::

## 示例 {#example}

```text
SADD demo:tags java jdbc
SSCAN demo:tags 0 MATCH j* COUNT 10
```
