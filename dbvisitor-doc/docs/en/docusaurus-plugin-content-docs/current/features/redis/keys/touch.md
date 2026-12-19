---
id: touch
sidebar_position: 24
title: TOUCH
description: "dbVisitor Redis TOUCH. Update the access information of keys. Syntax — TOUCH key [key ...]. Update count — Number of keys that were TOUCHed."
keywords: ["dbVisitor", "TOUCH", "Redis", "keys", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [TOUCH](https://redis.io/docs/latest/commands/touch/).
:::

Update the access information of keys.

## Syntax {#syntax}

```text
TOUCH key [key ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Number of keys that were TOUCHed. |

## Example {#example}

```text
SET demo:message hello
TOUCH demo:message
```
