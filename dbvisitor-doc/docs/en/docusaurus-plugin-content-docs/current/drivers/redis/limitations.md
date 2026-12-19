---
id: limitations
sidebar_position: 5
title: Usage Limitations
description: "dbVisitor — Redis JDBC / Usage Limitations. JDBC Batch, transactions, savepoints and updatable ResultSets are not supported."
keywords: ["dbVisitor", "Usage Limitations", "Redis JDBC", "customJedis", "JDBC Interfaces", "Database-Specific Restrictions", "JDBC"]
---

## JDBC Interfaces {#jdbc-interfaces}

JDBC Batch, transactions, savepoints and updatable ResultSets are not supported. Multiple commands and multi-row writes are not JDBC Batch. Metadata is partial; check the [shared JDBC interface limitations](../dev/limited.md) before integrating an ORM, connection pool or migration tool.

## Database-Specific Restrictions {#database-specific-restrictions}

Redis Cluster connections cannot select a nonzero database through `database`. The default client does not enable TLS; configure a custom client with `customJedis` when needed.

For exact command syntax and result semantics, see the [command reference](../../features/redis/about.md).
