---
id: brpop
sidebar_position: 8
title: BRPOP
description: "dbVisitor Redis BRPOP. Wait for an element and pop from the right end. Syntax — BRPOP key [key ...] timeout. ResultSet — ELEMENT field, STRING type."
keywords: ["dbVisitor", "BRPOP", "Redis", "list", "ResultSet", "JDBC", "ELEMENT"]
---

:::info[Note]
Official reference: [BRPOP](https://redis.io/docs/latest/commands/brpop/).
:::

Wait for an element and pop from the right end.

## Syntax {#syntax}

```text
BRPOP key [key ...] timeout
```

`timeout` is in seconds. Use a nonnegative integer literal; `0` waits indefinitely. The example inserts elements before waiting.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | ELEMENT field, STRING type |

:::caution[Caution]
With data, returns two `ELEMENT` rows: the key name first, then the element, not two columns in one row. Empty-queue timeouts can currently fail; use a Redis client for consumers requiring reliable timeout handling.
:::

## Example {#example}

```text
RPUSH demo:queue first second
BRPOP demo:queue 1
```
