---
id: move
sidebar_position: 1
title: MOVE
description: "通过 dbVisitor 执行 Redis MOVE，将键移到另一个逻辑数据库。语法为 MOVE key database。更新计数，如果 key 被移动，则为 1；未被移动则为 0。"
keywords: ["dbVisitor", "MOVE", "Redis", "服务器管理", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[MOVE](https://redis.io/docs/latest/commands/move/)。
:::

将键移到另一个逻辑数据库。

## 语法 {#syntax}

```text
MOVE key database
```

逻辑数据库编号从 0 开始；Redis Cluster 不支持切换多个逻辑数据库。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 如果 key 被移动，则为 1；未被移动则为 0 |

## 示例 {#example}

```text
SET demo:message hello
MOVE demo:message 1
```
