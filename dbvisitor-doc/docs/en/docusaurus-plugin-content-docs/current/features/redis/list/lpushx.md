---
id: lpushx
sidebar_position: 16
title: LPUSHX
description: "dbVisitor Redis LPUSHX. Push onto the left end only if the list exists. Syntax — LPUSHX key element [element ...]. Update count — Length of the list after the PUSH operation."
keywords: ["dbVisitor", "LPUSHX", "Redis", "list", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [LPUSHX](https://redis.io/docs/latest/commands/lpushx/).
:::

Push onto the left end only if the list exists.

## Syntax {#syntax}

```text
LPUSHX key element [element ...]
```

Arguments are pushed onto the head in sequence: `first second` produces `second, first` at the head.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Length of the list after the PUSH operation. |

## Example {#example}

```text
RPUSH demo:queue first
LPUSHX demo:queue second
```
