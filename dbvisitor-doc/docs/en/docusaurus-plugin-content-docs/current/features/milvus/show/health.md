---
id: health
sidebar_position: 15
title: SHOW HEALTH
description: "dbVisitor — Milvus / SHOW HEALTH. Use executeQuery() or execute() to read the ResultSet. IS_HEALTHY=false still returns reasons and quota states."
keywords: ["dbVisitor", "SHOW HEALTH", "Milvus", "checkHealth", "executeQuery", "ResultSet", "RPC"]
---

:::info[Note]
SDK method: `checkHealth`.
:::

```sql
SHOW HEALTH;
```

| Statement | Returned columns |
| --- | --- |
| SHOW HEALTH | IS_HEALTHY: BOOLEAN; REASONS, QUOTA_STATES: JSON array text / VARCHAR |

Use executeQuery() or execute() to read the ResultSet. This command reads server state without loading collections, flushing data or scanning entities.

IS_HEALTHY=false still returns reasons and quota states. Authentication or RPC failures raise SQLException.
