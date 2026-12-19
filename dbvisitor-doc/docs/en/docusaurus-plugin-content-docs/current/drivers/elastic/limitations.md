---
id: limitations
sidebar_position: 5
title: Usage Limitations
description: "dbVisitor — Elasticsearch JDBC / Usage Limitations. JDBC Batch, transactions, savepoints and updatable ResultSets are not supported."
keywords: ["dbVisitor", "Usage Limitations", "Elasticsearch JDBC", "_ID", "_DOC", "JDBC Interfaces", "Database-Specific Restrictions"]
---

## JDBC Interfaces {#jdbc-interfaces}

JDBC Batch, transactions, savepoints and updatable ResultSets are not supported. Multiple commands and multi-row writes are not JDBC Batch. Metadata is partial; check the [shared JDBC interface limitations](../dev/limited.md) before integrating an ORM, connection pool or migration tool.

## Database-Specific Restrictions {#database-specific-restrictions}

Requests use REST-style commands; arbitrary relational SQL is not automatically translated into Elasticsearch queries. Pre-reading expands document fields by default; when disabled, read the dedicated result columns such as `_ID` and `_DOC`.

For exact command syntax and result semantics, see the [command reference](../../features/elastic/about.md).

The `clientName` connection parameter has no effect. Use `customElastic` for advanced client configuration.
