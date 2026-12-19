---
id: rpushx
sidebar_position: 18
title: RPUSHX
description: "dbVisitor Redis RPUSHX. Push onto the right end only if the list exists. Syntax — RPUSHX key element [element ...]."
keywords: ["dbVisitor", "RPUSHX", "Redis", "list", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [RPUSHX](https://redis.io/docs/latest/commands/rpushx/).
:::

Push onto the right end only if the list exists.

## Syntax {#syntax}

```text
RPUSHX key element [element ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Length of the list after the PUSH operation. |

## Example {#example}

```text
RPUSH demo:queue first
RPUSHX demo:queue second
```
