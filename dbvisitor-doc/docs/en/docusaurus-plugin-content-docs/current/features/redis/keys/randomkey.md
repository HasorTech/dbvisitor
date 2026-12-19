---
id: randomkey
sidebar_position: 20
title: RANDOMKEY
description: "dbVisitor Redis RANDOMKEY. Read a random key name from the current logical database. Syntax — RANDOMKEY. ResultSet — KEY field, STRING type."
keywords: ["dbVisitor", "RANDOMKEY", "Redis", "keys", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [RANDOMKEY](https://redis.io/docs/latest/commands/randomkey/).
:::

Read a random key name from the current logical database.

## Syntax {#syntax}

```text
RANDOMKEY
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | KEY field, STRING type |

## Example {#example}

```text
RANDOMKEY
```
