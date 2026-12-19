---
id: hrandfield
sidebar_position: 21
title: HRANDFIELD
description: "dbVisitor Redis HRANDFIELD. Read random hash fields, optionally with their values. Syntax — HRANDFIELD key [count [WITHVALUES]]."
keywords: ["dbVisitor", "HRANDFIELD", "Redis", "hash", "ResultSet", "JDBC", "WITHVALUES"]
---

:::info[Note]
Official reference: [HRANDFIELD](https://redis.io/docs/latest/commands/hrandfield/).
:::

Read random hash fields, optionally with their values.

## Syntax {#syntax}

```text
HRANDFIELD key [count [WITHVALUES]]
```

Omit `count` for one field. Positive counts return distinct fields; negative counts allow repeats. `WITHVALUES` must follow `count`.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | FIELD field, STRING type<br/>VALUE field, STRING type (when using WITHVALUES) |

## Example {#example}

```text
HSET demo:user name mali age 18
HRANDFIELD demo:user 2 WITHVALUES
```
