---
id: vector-handler
sidebar_position: 9
title: 8.9 Vector Type Handlers
description: "Map PostgreSQL and ClickHouse vectors to Java lists with field-specific dbVisitor handlers. The Milvus JDBC driver accepts vector parameters directly."
keywords: ["dbVisitor", "PgVectorTypeHandler", "ChVectorTypeHandler", "PostgreSQL", "ClickHouse", "Milvus", "vector mapping"]
---

Vector type handlers read and write vector fields. They are in the `net.hasor.dbvisitor.types.handler.vector` package.

| Database field type | Java property type | Type handler |
| --- | --- | --- |
| PostgreSQL `vector(n)` | `List<Float>` | `PgVectorTypeHandler` |
| ClickHouse `Array(Float32)` | `List<Float>` | `ChVectorTypeHandler` |

## Configure Field Mapping {#configure-field-mapping}

Specify the handler on the vector property. Do not register one vector handler globally for all `List` properties.

```java
import java.util.List;
import net.hasor.dbvisitor.mapping.Column;
import net.hasor.dbvisitor.mapping.Table;
import net.hasor.dbvisitor.types.handler.vector.PgVectorTypeHandler;

@Table("documents")
public class Document {
    @Column(typeHandler = PgVectorTypeHandler.class)
    private List<Float> embedding;

    public List<Float> getEmbedding() {
        return embedding;
    }

    public void setEmbedding(List<Float> embedding) {
        this.embedding = embedding;
    }
}
```

For a ClickHouse `Array(Float32)` field, keep the same property type and use `ChVectorTypeHandler` instead.

Entity reads and writes use the field's handler. The builder API's `vectorBy*` and `orderBy*` methods also use it to bind query vectors. See [Vector Queries](../core/vector_query/mapping) for API usage.

## Handler Behavior {#handler-behavior}

- `PgVectorTypeHandler`: binds parameters in pgvector text format and reads them as `List<Float>`; accepts `null`.
- `ChVectorTypeHandler`: reads and writes `Array(Float32)` through JDBC arrays and returns `List<Float>`; rejects `null` vectors.

:::info
The Milvus JDBC driver handles vector parameters directly; neither handler above is required. See [Milvus vector parameter binding](../../features/milvus/types/vectors.md#vector-data-format-support) for the Java types accepted by each vector field type.
:::

After mapping the field, check distance functions, dimensions and index requirements for [PostgreSQL](../../features/postgresql/vectors.mdx) or [ClickHouse](../../features/clickhouse/vectors.md#knn-ordering).
