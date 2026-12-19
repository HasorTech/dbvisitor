---
id: sunionstore
sidebar_position: 17
title: SUNIONSTORE
description: "dbVisitor Redis SUNIONSTORE. Store a set union at the destination. Syntax — SUNIONSTORE destination key [key ...]. Update count — Number of elements in the resulting set."
keywords: ["dbVisitor", "SUNIONSTORE", "Redis", "set", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [SUNIONSTORE](https://redis.io/docs/latest/commands/sunionstore/).
:::

Store a set union at the destination.

## Syntax {#syntax}

```text
SUNIONSTORE destination key [key ...]
```

The result overwrites `destination`; an empty result removes the destination key.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Number of elements in the resulting set. |

## Example {#example}

```text
SADD demo:tags java jdbc
SADD demo:other rust
SUNIONSTORE demo:all demo:tags demo:other
```
