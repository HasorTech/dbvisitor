---
id: renamenx
sidebar_position: 22
title: RENAMENX
description: "dbVisitor Redis RENAMENX. Rename a key only if the destination does not exist. Syntax — RENAMENX key newkey."
keywords: ["dbVisitor", "RENAMENX", "Redis", "keys", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [RENAMENX](https://redis.io/docs/latest/commands/renamenx/).
:::

Rename a key only if the destination does not exist.

## Syntax {#syntax}

```text
RENAMENX key newkey
```

A missing source key causes an error.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | 1 if key was renamed; 0 if target key already exists. |

## Example {#example}

```text
SET demo:original hello
RENAMENX demo:original demo:new-name
```
