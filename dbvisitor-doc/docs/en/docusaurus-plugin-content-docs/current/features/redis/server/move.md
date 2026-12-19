---
id: move
sidebar_position: 1
title: MOVE
description: "dbVisitor Redis MOVE. Move a key to another logical database. Syntax — MOVE key database. Update count — 1 if key was moved; 0 otherwise."
keywords: ["dbVisitor", "MOVE", "Redis", "server", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [MOVE](https://redis.io/docs/latest/commands/move/).
:::

Move a key to another logical database.

## Syntax {#syntax}

```text
MOVE key database
```

Logical database numbers start at zero. Redis Cluster does not support switching between logical databases.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | 1 if key was moved; 0 otherwise |

## Example {#example}

```text
SET demo:message hello
MOVE demo:message 1
```
