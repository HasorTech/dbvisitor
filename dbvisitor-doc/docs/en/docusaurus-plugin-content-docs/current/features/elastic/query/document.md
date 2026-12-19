---
id: document
sidebar_position: 3
title: Document Source and Query Explanation
description: "dbVisitor — Elasticsearch / Document Source and Query Explanation. The ID is the document _id, not the business field uid."
keywords: ["dbVisitor", "Document Source and Query Explanation", "Elasticsearch", "_source", "_explain", "Read Document Source by ID", "Explain a Match"]
---

:::info[Note]
REST endpoints: `_source` and `_explain`.
:::

## Read Document Source by ID {#read-document-source-by-id}

```text
GET /user_info/_source/1001
```

The ID is the document `_id`, not the business field uid.

## Explain a Match {#explain-a-match}

```text
GET /user_info/_explain/1001 {"query":{"term":{"name":"mali"}}}
```

Explains whether a specific document matches the query; it is not a search-hit list.
