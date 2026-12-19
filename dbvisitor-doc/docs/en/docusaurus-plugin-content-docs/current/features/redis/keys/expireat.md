---
id: expireat
sidebar_position: 7
title: EXPIREAT
description: "dbVisitor Redis EXPIREAT. Set key expiration using a Unix timestamp in seconds. Syntax — EXPIREAT key unix-seconds [NX | XX | GT | LT]."
keywords: ["dbVisitor", "EXPIREAT", "Redis", "keys", "Update count", "JDBC", "NX"]
---

:::info[Note]
Official reference: [EXPIREAT](https://redis.io/docs/latest/commands/expireat/).
:::

Set key expiration using a Unix timestamp in seconds.

## Syntax {#syntax}

```text
EXPIREAT key unix-seconds [NX | XX | GT | LT]
```

`NX` sets only absent expirations; `XX` changes existing expirations; `GT/LT` only extend/shorten them. An expiration at or before the current time deletes the key immediately.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | 1 if timeout was set; 0 otherwise. |

## Example {#example}

```text
SET demo:message hello
EXPIREAT demo:message 2000000000
```
