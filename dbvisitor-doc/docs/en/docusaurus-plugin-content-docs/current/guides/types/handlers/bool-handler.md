---
id: bool-handler
sidebar_position: 2
title: Boolean Types
description: "Select a dbVisitor handler for Java booleans. IntegerAsBooleanTypeHandler reads zero as false and any nonzero integer as true."
keywords: ["dbVisitor", "BooleanTypeHandler", "IntegerAsBooleanTypeHandler", "java.lang.Boolean", "type handlers", "integer flags", "boolean values"]
---

<span id="boolean-type-handler" />

# Boolean Types

Boolean type handlers are located in the `net.hasor.dbvisitor.types.handler.bool` package.

## Handler List {#handler-list}

| Handler | Java Type | Purpose |
|---|---|---|
| `BooleanTypeHandler` | `java.lang.Boolean`, `boolean` | Reads and writes boolean type data |

## Integer Boolean Values {#integer-boolean-values}

:::tip
If the database stores boolean values as integers (0/1), you can use `IntegerAsBooleanTypeHandler` (in the number package). Any non-zero integer will be parsed as `true`.
:::
