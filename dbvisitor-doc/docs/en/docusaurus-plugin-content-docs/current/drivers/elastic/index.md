---
sidebar_position: 2
title: Introduction
description: "Elasticsearch JDBC driver setup, connections and usage. jdbc-elastic is an independent JDBC driver."
keywords: ["dbVisitor", "Introduction", "Elasticsearch JDBC", "jdbc-elastic", "Connection", "Features", "Metadata Queries"]
sidebar_label: "JDBC Elastic"
---

`jdbc-elastic` is an independent JDBC driver. Access Elasticsearch with REST-style commands for document reads and writes, searches and index management. Use `Connection`, `PreparedStatement` and `ResultSet` directly; dbVisitor APIs are optional.

## Features {#features}

- Bind request parameters with PreparedStatement and read search results through ResultSet.
- Read and write documents, manage indexes, search, count and run `_cat` queries.
- Expand document fields into result columns and configure pre-read thresholds and cache storage.

## Metadata Queries {#metadata-queries}

Query through `connection.getMetaData()`:

| JDBC method | Result |
| --- | --- |
| `getCatalogs()` | Empty result; no separate catalog namespace |
| `getTables()` | Indices |
| `getColumns()` | Fields declared in mappings |
| `getSchemas()` | Empty result |
| `getTableTypes()` | `TABLE` |

## Get Connected {#get-connected}

1. [Add dependencies](dependencies.mdx): Maven or Gradle configuration.
2. [Connect to the database](connection.mdx): JDBC URL, credentials and connection examples.
3. [Configure parameters](params.md): names, defaults and units.
4. [Usage limitations](limitations.md): JDBC support and database-specific restrictions.

## Before You Connect {#before-you-connect}

- Commands must use the syntax supported by this driver; arbitrary relational SQL is not translated.
- JDBC batch and transactions are not supported. Check the [shared JDBC limitations](../dev/limited.md) before integrating a connection pool, ORM or other JDBC tool.

When using dbVisitor APIs, Elastic6 and Elastic7 dialects are available.

[Command reference](../../features/elastic/about.md) · [Query Operations](../../features/elastic/dbvisitor/query.mdx) · [Data Writes](../../features/elastic/dbvisitor/write.mdx)

[Vector searches](../../features/elastic/dbvisitor/vectors.mdx)
