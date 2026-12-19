---
id: ping
sidebar_position: 4
title: PING
description: "dbVisitor Redis PING. Check the connection, optionally echoing a message. Syntax — PING [message]. ResultSet — RESULT field, STRING type."
keywords: ["dbVisitor", "PING", "Redis", "server", "ResultSet", "JDBC", "PONG"]
---

:::info[Note]
Official reference: [PING](https://redis.io/docs/latest/commands/ping/).
:::

Check the connection, optionally echoing a message.

## Syntax {#syntax}

```text
PING [message]
```

Without an argument, returns `PONG`; otherwise returns the supplied text.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, STRING type |

## Example {#example}

```text
PING
PING hello
```
