---
id: smove
sidebar_position: 11
title: SMOVE
description: "dbVisitor Redis SMOVE. Move a member between sets. Syntax — SMOVE source destination member. Update count — 1 if element was moved; 0 otherwise."
keywords: ["dbVisitor", "SMOVE", "Redis", "set", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [SMOVE](https://redis.io/docs/latest/commands/smove/).
:::

Move a member between sets.

## Syntax {#syntax}

```text
SMOVE source destination member
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | 1 if element was moved; 0 otherwise |

## Example {#example}

```text
SADD demo:tags java jdbc
SMOVE demo:tags demo:other java
```
