---
sidebar_position: 5
title: Introduction
description: "dbVisitor — Redis JDBC / Introduction. jdbc-redis is an independent JDBC driver. Access Redis strings, hashes, lists, sets and sorted sets using native commands."
keywords: ["dbVisitor", "Introduction", "Redis JDBC", "jdbc-redis", "Connection", "Features", "Metadata Queries"]
sidebar_label: "JDBC Redis"
---

`jdbc-redis` is an independent JDBC driver. Access Redis strings, hashes, lists, sets and sorted sets using native commands. Use `Connection`, `PreparedStatement` and `ResultSet` directly; dbVisitor APIs are optional.

## Features {#features}

- Use common String, Hash, List, Set and Sorted Set commands.
- Bind command parameters through PreparedStatement and read responses as result sets or update counts.
- Connect to standalone Redis or Redis Cluster and configure authentication, timeouts and cluster pooling.

## Metadata Queries {#metadata-queries}

Query through `connection.getMetaData()`:

| JDBC method | Result |
| --- | --- |
| `getCatalogs()` | The selected database number, such as `0` |
| `getTables()` | Empty result; keys are not tables |
| `getColumns()` | Empty result |
| `getSchemas()` | Empty result |
| `getTableTypes()` | Empty result |

After a successful database change, `getCatalogs()` returns the new database number. It does not enumerate all configured databases.

## Get Connected {#get-connected}

1. [Add dependencies](dependencies.mdx): Maven or Gradle configuration.
2. [Connect to the database](connection.mdx): JDBC URL, credentials and connection examples.
3. [Configure parameters](params.md): names, defaults and units.
4. [Usage limitations](limitations.md): JDBC support and database-specific restrictions.

## Before You Connect {#before-you-connect}

- Commands must use the syntax supported by this driver; arbitrary relational SQL is not translated.
- JDBC batch and transactions are not supported. Check the [shared JDBC limitations](../dev/limited.md) before integrating a connection pool, ORM or other JDBC tool.
- The JDBC URL prefix is `jdbc:dbvisitor:jedis://`, not `redis://`.

[Command reference](../../features/redis/about.md) · [Query Operations](../../features/redis/dbvisitor/query.mdx) · [Data Writes](../../features/redis/dbvisitor/write.mdx)
