---
id: mget
sidebar_position: 12
title: MGET
description: "dbVisitor Redis MGET. Read multiple string keys. Syntax — MGET key [key ...]. ResultSet — KEY field, STRING type, VALUE field, STRING type."
keywords: ["dbVisitor", "MGET", "Redis", "string", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [MGET](https://redis.io/docs/latest/commands/mget/).
:::

Read multiple string keys.

## Syntax {#syntax}

```text
MGET key [key ...]
```

Each distinct key produces one row; missing keys have a null `VALUE`. Repeated keys are collapsed to one row.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | KEY field, STRING type<br/>VALUE field, STRING type |

## Example {#example}

```text
MSET demo:name mali demo:city Shanghai
MGET demo:name demo:city
```
