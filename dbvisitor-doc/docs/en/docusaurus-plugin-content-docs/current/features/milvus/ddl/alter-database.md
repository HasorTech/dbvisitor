---
id: alter-database
sidebar_position: 2
title: ALTER DATABASE
description: "dbVisitor — Milvus / ALTER DATABASE. SET values can be bound with ?; property names cannot. DROP removes only the listed properties, not the database."
keywords: ["dbVisitor", "ALTER DATABASE", "Milvus", "alterDatabaseProperties", "dropDatabaseProperties", "Alter Database Properties", "PROPERTIES"]
---

:::info[Note]
SDK methods: `alterDatabaseProperties`, `dropDatabaseProperties`.
:::

## Alter Database Properties {#alter-database-properties}

```text
ALTER DATABASE db_name SET PROPERTIES ("key" = "value", ...);
ALTER DATABASE db_name DROP PROPERTIES ("key", ...);
```

SET values can be bound with `?`; property names cannot. DROP removes only the listed properties, not the database.
