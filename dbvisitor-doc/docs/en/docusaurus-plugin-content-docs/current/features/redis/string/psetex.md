---
id: psetex
sidebar_position: 15
title: PSETEX
description: "dbVisitor Redis PSETEX. Write a string with an expiration in milliseconds. Syntax — PSETEX key milliseconds value."
keywords: ["dbVisitor", "PSETEX", "Redis", "string", "Update count", "JDBC", "EX"]
---

:::info[Note]
Official reference: [PSETEX](https://redis.io/docs/latest/commands/psetex/).
:::

Write a string with an expiration in milliseconds.

## Syntax {#syntax}

```text
PSETEX key milliseconds value
```

The corresponding `EX`, `PX` or `NX` option of [SET](set.md) is also available.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Returns 1 if successful; 0 otherwise. (Success when status is "OK") |

## Example {#example}

```text
PSETEX demo:message 60000 hello
```
