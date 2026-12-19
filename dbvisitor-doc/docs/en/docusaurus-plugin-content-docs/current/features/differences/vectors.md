---
id: vectors
sidebar_position: 5
title: 5. Vector Operations
description: "Check vector storage and search separately in dbVisitor. Compare nearest-neighbor ordering, distance thresholds and scalar filters by data source."
keywords: ["dbVisitor", "KNN", "pgvector", "ClickHouse", "Milvus", "vector mapping", "nearest neighbors", "distance filters"]
hide_table_of_contents: true
---

import CapabilityTable from '@site/src/components/CapabilityTable';
import matrix from '@site/src/data/capabilities/tables/vectors.json';

Check vector reads and writes first, then confirm which [vector queries](../../guides/core/vector_query/about) the builder supports. To search within one category, check how to [combine scalar filters and vector search](../../guides/core/vector_query/combined.md#combination-pattern).

<CapabilityTable matrix={matrix} showCounts={false} />

- Vector Type Mapping: vector field mapping and reads/writes. See [8.9 Vector Type Handlers](../../guides/types/vector-handler) for configuration.
- Vector Search: nearest-neighbor ordering, range filters, and combined vector/scalar conditions. Vector storage support does not imply builder-based vector search.
