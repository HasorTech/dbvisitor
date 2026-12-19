---
id: info
sidebar_position: 7
title: INFO
description: "dbVisitor Redis INFO. Read server information as metric rows. Syntax — INFO [section]. ResultSet — GROUP, NAME and VALUE fields, all STRING."
keywords: ["dbVisitor", "INFO", "Redis", "server", "ResultSet", "JDBC", "GROUP"]
---

:::info[Note]
Official reference: [INFO](https://redis.io/docs/latest/commands/info/).
:::

Read server information as metric rows.

## Syntax {#syntax}

```text
INFO [section]
```

Omit `section` for default information or select one group, such as `server`, `memory` or `stats`. `GROUP` is the group name, `NAME` the metric name and `VALUE` its raw text.

## Results {#results}

| Return | Rows | Content |
| --- | --- | --- |
| ResultSet | multiple | GROUP, NAME and VALUE fields, all STRING. |

## Example {#example}

```text
INFO server
```
