---
id: setex
sidebar_position: 16
title: SETEX
description: "dbVisitor Redis SETEX. Write a string with an expiration in seconds. Syntax — SETEX key seconds value. The corresponding EX, PX or NX option of SET is also available."
keywords: ["dbVisitor", "SETEX", "Redis", "string", "Update count", "JDBC", "EX"]
---

:::info[Note]
Official reference: [SETEX](https://redis.io/docs/latest/commands/setex/).
:::

Write a string with an expiration in seconds.

## Syntax {#syntax}

```text
SETEX key seconds value
```

The corresponding `EX`, `PX` or `NX` option of [SET](set.md) is also available.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Returns 1 if successful; 0 otherwise. (Success when status is "OK") |

## Example {#example}

```text
SETEX demo:message 60 hello
```
