---
id: rename
sidebar_position: 21
title: RENAME
description: "通过 dbVisitor 执行 Redis RENAME，重命名键，覆盖已存在的目标键。语法为 RENAME key newkey。更新计数，成功返回 1；目标键已存在时会被覆盖，源键不存在时报错。"
keywords: ["dbVisitor", "RENAME", "Redis", "键管理", "更新计数", "JDBC"]
---

:::info[说明]
官方文档：[RENAME](https://redis.io/docs/latest/commands/rename/)。
:::

重命名键，覆盖已存在的目标键。

## 语法 {#syntax}

```text
RENAME key newkey
```

源键不存在时报错。

## 返回结果 {#results}

| 返回形式 | 行数 | 内容 |
| --- | --- | --- |
| 更新计数 | -- | 成功返回 1；目标键已存在时会被覆盖，源键不存在时报错 |

## 示例 {#example}

```text
SET demo:original hello
RENAME demo:original demo:renamed
```
