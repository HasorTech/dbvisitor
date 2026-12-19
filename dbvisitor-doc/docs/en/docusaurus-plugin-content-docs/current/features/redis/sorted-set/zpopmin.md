---
id: zpopmin
sidebar_position: 5
title: ZPOPMIN
description: "dbVisitor Redis ZPOPMIN. Pop the lowest-scoring members. Syntax — ZPOPMIN key [count]. ResultSet — ELEMENT field, STRING type, SCORE field, DOUBLE type."
keywords: ["dbVisitor", "ZPOPMIN", "Redis", "sorted set", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [ZPOPMIN](https://redis.io/docs/latest/commands/zpopmin/).
:::

Pop the lowest-scoring members.

## Syntax {#syntax}

```text
ZPOPMIN key [count]
```

Omit `count` to pop one member; otherwise pop at most `count` members.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | ELEMENT field, STRING type<br/>SCORE field, DOUBLE type |

:::caution[Caution]
Omitting count on an empty set can currently fail. Supply an explicit count when the set may be empty, such as `1` in the example.
:::

## Example {#example}

```text
ZADD demo:ranking 10 alice 20 bob
ZPOPMIN demo:ranking 1
```
