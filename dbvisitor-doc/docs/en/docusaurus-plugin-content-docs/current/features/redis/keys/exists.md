---
id: exists
sidebar_position: 5
title: EXISTS
description: "dbVisitor Redis EXISTS. Count existing keys among the supplied names. Syntax — EXISTS key [key ...]. ResultSet — RESULT field, LONG type."
keywords: ["dbVisitor", "EXISTS", "Redis", "keys", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [EXISTS](https://redis.io/docs/latest/commands/exists/).
:::

Count existing keys among the supplied names.

## Syntax {#syntax}

```text
EXISTS key [key ...]
```

Repeated names of existing keys are counted repeatedly.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | RESULT field, LONG type |

## Example {#example}

```text
SET demo:message hello
EXISTS demo:message demo:missing
```
