---
id: hdel
sidebar_position: 1
title: HDEL
description: "dbVisitor Redis HDEL. Remove fields from a hash. Syntax — HDEL key field [field ...]."
keywords: ["dbVisitor", "HDEL", "Redis", "hash", "Update count", "JDBC"]
---

:::info[Note]
Official reference: [HDEL](https://redis.io/docs/latest/commands/hdel/).
:::

Remove fields from a hash.

## Syntax {#syntax}

```text
HDEL key field [field ...]
```

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| Update count | -- | Number of fields deleted from the hash, not including non-existing fields. Returns 0 if the key does not exist. |

## Example {#example}

```text
HSET demo:user name mali age 18
HDEL demo:user age
```
