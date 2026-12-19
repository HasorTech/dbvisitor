---
id: lpop
sidebar_position: 5
title: LPOP
description: "dbVisitor Redis LPOP. Pop elements from the left end. Syntax — LPOP key [count]. ResultSet — ELEMENT field, STRING type."
keywords: ["dbVisitor", "LPOP", "Redis", "list", "ResultSet", "JDBC"]
---

:::info[Note]
Official reference: [LPOP](https://redis.io/docs/latest/commands/lpop/).
:::

Pop elements from the left end.

## Syntax {#syntax}

```text
LPOP key [count]
```

Omit `count` to pop one element; otherwise pop at most `count` elements.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | ELEMENT field, STRING type |

## Example {#example}

```text
RPUSH demo:queue first second
LPOP demo:queue 2
```
