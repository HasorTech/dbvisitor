---
id: internal
sidebar_position: 7
hide_table_of_contents: true
title: 3.7 Internal Packages
description: "Identify internal dbVisitor implementation packages and understand why application code should avoid dependencies on types under internal."
keywords: ["dbVisitor", "Internal Packages", "Your Project", "internal", "API"]
---

# 3.7 Internal Packages

Anything under an “internal” package is not part of the dbVisitor public API and may change in backward-incompatible ways.
Classes and interfaces in these packages can be used anywhere inside the dbVisitor codebase,
and changes (or removals) may happen without notice.
