---
id: persist
sidebar_position: 17
title: PERSIST
description: "dbVisitor Redis PERSIST. Remove a key's expiration. Syntax — PERSIST key. Update count — 1 when the key's expiry is removed; 0 when the key does not exist or has no expiry."
keywords: ["dbVisitor", "PERSIST", "Redis", "keys", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [PERSIST](https://redis.io/docs/latest/commands/persist/).
:::

Remove a key's expiration.

## Syntax {#syntax}

```text
PERSIST key
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | 1 when the key's expiry is removed; 0 when the key does not exist or has no expiry |

## Example {#example}

```text
SET demo:message hello EX 60
PERSIST demo:message
```
