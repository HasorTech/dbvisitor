---
id: ltrim
sidebar_position: 22
title: LTRIM
description: "dbVisitor Redis LTRIM. Keep only the elements in an index range. Syntax — LTRIM key start stop. Update count — 1 if successful, 0 otherwise. (Success when status is \"OK\")."
keywords: ["dbVisitor", "LTRIM", "Redis", "list", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [LTRIM](https://redis.io/docs/latest/commands/ltrim/).
:::

Keep only the elements in an index range.

## Syntax {#syntax}

```text
LTRIM key start stop
```

`start/stop` are zero-based and inclusive; `-1` denotes the last element.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | 1 if successful, 0 otherwise. (Success when status is "OK") |

## Example {#example}

```text
RPUSH demo:queue first second third
LTRIM demo:queue 0 1
```
