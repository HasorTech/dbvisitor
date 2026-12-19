---
id: sinterstore
sidebar_position: 7
title: SINTERSTORE
description: "dbVisitor Redis SINTERSTORE. Store a set intersection at the destination. Syntax — SINTERSTORE destination key [key ...]."
keywords: ["dbVisitor", "SINTERSTORE", "Redis", "set", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [SINTERSTORE](https://redis.io/docs/latest/commands/sinterstore/).
:::

Store a set intersection at the destination.

## Syntax {#syntax}

```text
SINTERSTORE destination key [key ...]
```

The result overwrites `destination`; an empty result removes the destination key.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Number of elements in the resulting set. |

## Example {#example}

```text
SADD demo:tags java jdbc
SADD demo:other java
SINTERSTORE demo:common demo:tags demo:other
```
