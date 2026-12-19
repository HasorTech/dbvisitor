---
id: stream-handler
sidebar_position: 7
title: 8.7 流类型处理器
description: "用 dbVisitor 的 InputStream 和 Reader 处理 BLOB、CLOB 与 SQLXML，区分通过 JDBC 流读写和先将字节或字符串复制到内存的处理器。"
keywords: ["dbVisitor", "InputStream", "Reader", "BLOB", "CLOB", "SQLXML", "BlobAsInputStreamTypeHandler", "流类型处理器"]
---

<span id="stream-type-handlers" />

# 8.7 流类型处理器

流类型处理器位于 `net.hasor.dbvisitor.types.handler.io` 包中。

## InputStream 处理器 {#inputstream-handlers}

| 类型处理器 | 作用 |
|---|---|
| `BlobAsInputStreamTypeHandler` | 以 getBlob/setBlob 方式，以流形式直接读写 BLOB 数据 |
| `BytesAsInputStreamTypeHandler` | 以 getBytes/setBytes 方式，将流数据拷贝到内存后进行读写 |
| `SqlXmlAsInputStreamTypeHandler` | 以 getSQLXML/setSQLXML 方式，借助 binaryStream 进行数据读写 |

## Reader 处理器 {#reader-handlers}

| 类型处理器 | 作用 |
|---|---|
| `ClobAsReaderTypeHandler` | 以 getClob/setClob 方式，以流形式直接读写 CLOB 数据 |
| `NClobAsReaderTypeHandler` | 以 getNClob/setNClob 方式，以流形式直接读写 NCLOB 数据 |
| `NStringAsReaderTypeHandler` | 以 getNString/setNString 方式，将流数据拷贝到内存后进行读写 |
| `SqlXmlAsReaderTypeHandler` | 以 getSQLXML/setSQLXML 方式，借助 characterStream 进行数据读写 |
| `StringAsReaderTypeHandler` | 以 getString/setString 方式，将流数据拷贝到内存后进行读写 |
