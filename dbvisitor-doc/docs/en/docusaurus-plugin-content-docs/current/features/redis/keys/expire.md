---
id: expire
sidebar_position: 6
title: EXPIRE
description: "dbVisitor Redis EXPIRE. Set a key lifetime in seconds. Syntax — EXPIRE key seconds [NX | XX | GT | LT]. Update count — 1 if timeout was set; 0 otherwise."
keywords: ["dbVisitor", "EXPIRE", "Redis", "keys", "Update count", "JDBC", "NX"]
---

:::info[Note]
Official reference: [EXPIRE](https://redis.io/docs/latest/commands/expire/).
:::

Set a key lifetime in seconds.

## Syntax {#syntax}

```text
EXPIRE key seconds [NX | XX | GT | LT]
```

`NX` sets only absent expirations; `XX` changes existing expirations; `GT/LT` only extend/shorten them. A lifetime of zero or less deletes the key immediately.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | 1 if timeout was set; 0 otherwise. |

## Example {#example}

```text
SET demo:message hello
EXPIRE demo:message 60
```
