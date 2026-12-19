---
id: unlink
sidebar_position: 3
title: UNLINK
description: "dbVisitor Redis UNLINK. Remove keys and reclaim their memory asynchronously. Syntax — UNLINK key [key ...]. Update count — Number of keys removed."
keywords: ["dbVisitor", "UNLINK", "Redis", "keys", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [UNLINK](https://redis.io/docs/latest/commands/unlink/).
:::

Remove keys and reclaim their memory asynchronously.

## Syntax {#syntax}

```text
UNLINK key [key ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Number of keys removed. |

## Example {#example}

```text
SET demo:message hello
UNLINK demo:message
```
