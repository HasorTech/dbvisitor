---
id: info
sidebar_position: 7
title: INFO
description: "通过 dbVisitor 执行 Redis INFO，读取服务器信息，按指标展开为结果行。语法为 INFO [section]。结果集，GROUP、NAME、VALUE 字段，均为 STRING 类型。"
keywords: ["dbVisitor", "INFO", "Redis", "服务器管理", "结果集", "JDBC", "GROUP"]
---

:::info[说明]
官方文档：[INFO](https://redis.io/docs/latest/commands/info/)。
:::

读取服务器信息，按指标展开为结果行。

## 语法 {#syntax}

```text
INFO [section]
```

省略 `section` 读取默认信息，或指定一个分组（如 `server`、`memory`、`stats`）。`GROUP` 为分组名，`NAME` 为指标名，`VALUE` 为原始文本值。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 结果集 | 多行 | GROUP、NAME、VALUE 字段，均为 STRING 类型。 |

## 示例 {#example}

```text
INFO server
```
