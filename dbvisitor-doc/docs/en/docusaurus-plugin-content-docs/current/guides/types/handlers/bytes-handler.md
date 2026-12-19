---
id: bytes-handler
sidebar_position: 6
title: Byte Array Types
description: "dbVisitor — Basic Type Handlers / Byte Array Types. Byte array type handlers are located in the net.hasor.dbvisitor.types.handler.bytes package."
keywords: ["dbVisitor", "Byte Array Types", "Basic Type Handlers", "BytesTypeHandler", "BytesAsBytesWrapTypeHandler", "Handler List"]
---

<span id="byte-array-type-handlers" />

# Byte Array Types

Byte array type handlers are located in the `net.hasor.dbvisitor.types.handler.bytes` package.

## Handler List {#handler-list}

| Handler | Java Type | Purpose |
|---|---|---|
| `BytesTypeHandler` | `byte[]` | Reads/writes byte[] data via getBytes/setBytes |
| `BytesAsBytesWrapTypeHandler` | `java.lang.Byte[]` | Reads/writes Byte[] wrapper type data via getBytes/setBytes |
| `BlobAsBytesTypeHandler` | `byte[]` | Reads/writes byte[] data via getBlob/setBlob |
| `BlobAsBytesWrapTypeHandler` | `java.lang.Byte[]` | Reads/writes Byte[] wrapper type data via getBlob/setBlob |
