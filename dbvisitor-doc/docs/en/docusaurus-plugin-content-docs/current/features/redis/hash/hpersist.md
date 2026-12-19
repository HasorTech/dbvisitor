---
id: hpersist
sidebar_position: 18
title: HPERSIST
description: "dbVisitor Redis HPERSIST. Remove field expiration. Syntax — HPERSIST key FIELDS numfields field [field ...]. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "HPERSIST", "Redis", "hash", "ResultSet", "JDBC", "RESULT"]
---

:::info[Note]
Official reference: [HPERSIST](https://redis.io/docs/latest/commands/hpersist/).
:::

Remove field expiration.

## Syntax {#syntax}

```text
HPERSIST key FIELDS numfields field [field ...]
```

Requires Redis 7.4+. `numfields` must match the number of following fields. Each field produces a `RESULT` row in argument order.

`1` means expiration removed; `-1` means the field had no expiration; `-2` means the field is missing.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | RESULT field, LONG type |

## Example {#example}

```text
HSET demo:user name mali
HEXPIRE demo:user 60 FIELDS 1 name
HPERSIST demo:user FIELDS 1 name
```
