---
id: vectors
sidebar_position: 5
title: 5. 向量操作
description: "比较各数据源对 dbVisitor 向量字段读写和构造器检索的支持，分别核对 KNN 近邻排序、距离阈值过滤以及向量与普通条件组合查询。"
keywords: ["dbVisitor", "KNN", "pgvector", "ClickHouse", "Milvus", "向量映射", "近邻排序", "距离过滤"]
hide_table_of_contents: true
---

import CapabilityTable from '@site/src/components/CapabilityTable';
import matrix from '@site/src/data/capabilities/tables/vectors.json';

先检查向量字段能否读写，再确认[向量查询](../../guides/core/vector_query/about)支持哪些条件。需要在分类内查找相似记录时，请核对[标量过滤与向量检索的组合方式](../../guides/core/vector_query/combined.md#combination-pattern)。

<CapabilityTable matrix={matrix} showCounts={false} />

- 向量类型映射：向量字段的映射与读写，配置见[8.9 向量类型处理器](../../guides/types/vector-handler)。
- 向量检索：近邻排序、范围过滤及向量与标量组合条件；支持向量读写不等于支持构造器向量检索。
