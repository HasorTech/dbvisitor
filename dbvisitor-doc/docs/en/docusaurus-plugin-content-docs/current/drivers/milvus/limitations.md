---
id: limitations
sidebar_position: 8
title: Usage Limitations
description: "dbVisitor — Milvus JDBC / Usage Limitations. JDBC Batch, transactions, savepoints and updatable ResultSets are not supported."
keywords: ["dbVisitor", "Usage Limitations", "Milvus JDBC", "JDBC Interfaces", "Database-Specific Restrictions", "JDBC", "ResultSets"]
---

## JDBC Interfaces {#jdbc-interfaces}

JDBC Batch, transactions, savepoints and updatable ResultSets are not supported. Multiple commands and multi-row writes are not JDBC Batch. Metadata is partial; check the [shared JDBC interface limitations](../dev/limited.md) before integrating an ORM, connection pool or migration tool.

## Database-Specific Restrictions {#database-specific-restrictions}

JOIN, GROUP BY, column aliases and scalar ORDER BY are unsupported. Paged UPDATE/DELETE operations are not atomic across pages; some writes may have succeeded when an error occurs. Inspect failure progress before deciding how to proceed. See [Versions and Supported Scope](../../features/milvus/compatibility.md) for server and vector feature requirements.

For exact command syntax and result semantics, see the [command reference](../../features/milvus/about.md).
