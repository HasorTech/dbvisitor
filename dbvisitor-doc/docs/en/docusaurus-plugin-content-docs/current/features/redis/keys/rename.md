---
id: rename
sidebar_position: 21
title: RENAME
description: "dbVisitor Redis RENAME. Rename a key, overwriting an existing destination. Syntax — RENAME key newkey. A missing source key causes an error."
keywords: ["dbVisitor", "RENAME", "Redis", "keys", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [RENAME](https://redis.io/docs/latest/commands/rename/).
:::

Rename a key, overwriting an existing destination.

## Syntax {#syntax}

```text
RENAME key newkey
```

A missing source key causes an error.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | 1 on success; an existing destination is overwritten, and a missing source causes an error |

## Example {#example}

```text
SET demo:original hello
RENAME demo:original demo:renamed
```
