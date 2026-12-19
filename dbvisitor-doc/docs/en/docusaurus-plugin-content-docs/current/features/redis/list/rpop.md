---
id: rpop
sidebar_position: 6
title: RPOP
description: "dbVisitor Redis RPOP. Pop elements from the right end. Syntax — RPOP key [count]. ResultSet — ELEMENT field, STRING type."
keywords: ["dbVisitor", "RPOP", "Redis", "list", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [RPOP](https://redis.io/docs/latest/commands/rpop/).
:::

Pop elements from the right end.

## Syntax {#syntax}

```text
RPOP key [count]
```

Omit `count` to pop one element; otherwise pop at most `count` elements.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | ELEMENT field, STRING type |

## Example {#example}

```text
RPUSH demo:queue first second
RPOP demo:queue 2
```
