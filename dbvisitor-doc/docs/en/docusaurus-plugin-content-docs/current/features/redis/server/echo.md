---
id: echo
sidebar_position: 5
title: ECHO
description: "dbVisitor Redis ECHO. Echo the supplied text. Syntax — ECHO message. ResultSet — RESULT field, STRING type."
keywords: ["dbVisitor", "ECHO", "Redis", "server", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [ECHO](https://redis.io/docs/latest/commands/echo/).
:::

Echo the supplied text.

## Syntax {#syntax}

```text
ECHO message
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, STRING type |

## Example {#example}

```text
ECHO hello
```
