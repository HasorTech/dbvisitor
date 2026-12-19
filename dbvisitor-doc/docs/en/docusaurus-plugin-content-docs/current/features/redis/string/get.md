---
id: get
sidebar_position: 2
title: GET
description: "dbVisitor Redis GET. Read a string. Syntax — GET key. ResultSet — VALUE: String in text mode; byte[] in binary mode."
keywords: ["dbVisitor", "GET", "Redis", "string", "ResultSet", "JDBC", "getBytes"]
---

:::info[Note]
Official reference: [GET](https://redis.io/docs/latest/commands/get/).
:::

Read a string.

## Syntax {#syntax}

```text
GET key
```

A missing key returns one row with a null `VALUE`.

A string key returns text. Bind the key as `byte[]` to read binary data with `getBytes()`; see [Type support](../dbvisitor/types.md).

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | 1 | VALUE: String in text mode; byte[] in binary mode |

## Example {#example}

```text
SET demo:message hello
GET demo:message
```
