---
id: del
sidebar_position: 2
title: DEL
description: "dbVisitor Redis DEL. Delete one or more keys. Syntax — DEL key [key ...]. Update count — Integer > 0 if one or more keys removed; 0 if none of the specified keys exist."
keywords: ["dbVisitor", "DEL", "Redis", "keys", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [DEL](https://redis.io/docs/latest/commands/del/).
:::

Delete one or more keys.

## Syntax {#syntax}

```text
DEL key [key ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Integer > 0 if one or more keys removed; 0 if none of the specified keys exist |

## Example {#example}

```text
SET demo:message hello
DEL demo:message
```
