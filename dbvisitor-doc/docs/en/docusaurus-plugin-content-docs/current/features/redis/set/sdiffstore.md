---
id: sdiffstore
sidebar_position: 4
title: SDIFFSTORE
description: "dbVisitor Redis SDIFFSTORE. Store a set difference at the destination. Syntax — SDIFFSTORE destination key [key ...]. Update count — Number of elements in the resulting set."
keywords: ["dbVisitor", "SDIFFSTORE", "Redis", "set", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [SDIFFSTORE](https://redis.io/docs/latest/commands/sdiffstore/).
:::

Store a set difference at the destination.

## Syntax {#syntax}

```text
SDIFFSTORE destination key [key ...]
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
SDIFFSTORE demo:diff demo:tags demo:other
```
