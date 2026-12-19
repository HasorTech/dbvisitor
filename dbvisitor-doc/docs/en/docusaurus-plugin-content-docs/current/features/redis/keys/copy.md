---
id: copy
sidebar_position: 1
title: COPY
description: "dbVisitor Redis COPY. Copy a key, optionally to another logical database. Syntax — COPY source destination [DB database] [REPLACE]."
keywords: ["dbVisitor", "COPY", "Redis", "keys", "Update count", "JDBC", "DB"]
---

:::info[Note]
Official reference: [COPY](https://redis.io/docs/latest/commands/COPY/).
:::

Copy a key, optionally to another logical database.

## Syntax {#syntax}

```text
COPY source destination [DB database] [REPLACE]
```

`DB` selects the destination logical database, defaulting to the current one. `REPLACE` allows overwriting an existing destination.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | 1 if successful; 0 if failed |

## Example {#example}

```text
SET demo:original hello
COPY demo:original demo:copy REPLACE
```
