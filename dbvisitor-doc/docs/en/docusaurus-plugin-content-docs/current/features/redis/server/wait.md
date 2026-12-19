---
id: wait
sidebar_position: 2
title: WAIT
description: "dbVisitor Redis WAIT. Wait for a number of replicas to acknowledge preceding writes. Syntax — WAIT replicas timeout. ResultSet — REPLICAS field, LONG type."
keywords: ["dbVisitor", "WAIT", "Redis", "server", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [WAIT](https://redis.io/docs/latest/commands/wait/).
:::

Wait for a number of replicas to acknowledge preceding writes.

## Syntax {#syntax}

```text
WAIT replicas timeout
```

`replicas` is the required acknowledgment count; `timeout` is in milliseconds, with zero waiting indefinitely. The returned count can fall short on timeout; preceding writes are not rolled back.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | REPLICAS field, LONG type |

## Example {#example}

```text
SET demo:message hello
WAIT 1 1000
```
