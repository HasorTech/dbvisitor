---
id: about
sidebar_position: 1
hide_table_of_contents: true
title: Arguments
description: "Choose how to pass values to dbVisitor SQL statements. Compare positional binding, named parameters from objects and rules for optional conditions."
keywords: ["dbVisitor", "JDBC", "SQL", "SqlArg", "positional arguments", "named arguments", "rule parameters"]
---

Bind query values by position or name. Use rules to include optional clauses. For table names and sort expressions, select from predefined SQL fragments.

## Guide {#guide}

- [Positional Arguments](./position): use `?` placeholders in SQL and supply values in order. Java arrays are zero-based; JDBC PreparedStatement parameter indexes start at 1.
- [Named Arguments](./named): use `:name`, `&name`, or `#{...}` to name arguments in SQL.
- [SQL Text Substitution](./inject.md#binding-vs-substitution) inserts `${...}` directly into SQL. Only substitute fragments from an application allowlist.
- [Rule-Based Arguments](./rule): use `@{...}` with the [Rule](../rules/about) mechanism to elegantly handle common dynamic SQL scenarios.
- [Interface-based Arguments](./interface): customize argument setting via interfaces for special scenarios.

## Additional Notes {#additional-notes}

- [Argument Options](./options): when using `#{...}` or `SqlArg` for arguments, you can specify extra options.
- [Escaping Parameter Markers](./escape): output literal `?`, `:`, and `&` without binding arguments.
