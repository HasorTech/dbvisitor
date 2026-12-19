---
id: bool-handler
sidebar_position: 2
title: 布尔类型
description: "在 dbVisitor 中为 Java 布尔字段选择类型处理器。用 IntegerAsBooleanTypeHandler 读取整数标志时，零映射为 false，非零值映射为 true。"
keywords: ["dbVisitor", "BooleanTypeHandler", "IntegerAsBooleanTypeHandler", "java.lang.Boolean", "类型处理器", "整数标志", "布尔值"]
---

<span id="boolean-type-handler" />

# 布尔类型

布尔类型处理器位于 `net.hasor.dbvisitor.types.handler.bool` 包中。

## 处理器列表 {#handler-list}

| 类型处理器 | Java 类型 | 作用 |
|---|---|---|
| `BooleanTypeHandler` | `java.lang.Boolean`, `boolean` | 处理布尔类型数据的读写 |

## 整数布尔值 {#integer-boolean-values}

:::tip
如果数据库中以整数（0/1）存储布尔值，可以使用 `IntegerAsBooleanTypeHandler`（位于 number 包），任何非零整数都会被解析为 `true`。
:::
