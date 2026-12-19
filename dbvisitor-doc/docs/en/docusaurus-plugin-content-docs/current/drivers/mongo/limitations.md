---
id: limitations
sidebar_position: 5
title: Usage Limitations
description: "dbVisitor — MongoDB JDBC / Usage Limitations. JDBC Batch, transactions, savepoints and updatable ResultSets are not supported."
keywords: ["dbVisitor", "Usage Limitations", "MongoDB JDBC", "customMongo", "connectTimeout", "JDBC Interfaces", "Database-Specific Restrictions"]
---

## JDBC Interfaces {#jdbc-interfaces}

JDBC Batch, transactions, savepoints and updatable ResultSets are not supported. JdbcTemplate batch operations can execute commands individually; this is neither JDBC Batch nor a transaction. See the [shared JDBC interface limitations](../dev/limited.md) for other interfaces.

## Database-Specific Restrictions {#database-specific-restrictions}

The database path in the URL is also used as the default authentication database. Selecting X-509 authentication does not enable TLS. Configure connection timeouts through `customMongo`; the `connectTimeout` connection property has no effect.

For exact command syntax and result semantics, see the [command reference](../../features/mongo/about.md).
