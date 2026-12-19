---
id: number-handler
sidebar_position: 3
title: 数字类型
description: "为 dbVisitor 的数值字段选择读写处理器，了解 NumberTypeHandler 的只读限制，以及如何将 PostgreSQL 的 money 类型映射到 BigDecimal。"
keywords: ["dbVisitor", "NumberTypeHandler", "BigDecimal", "BigInteger", "PostgreSQL", "money", "PgMoneyAsBigDecimalTypeHandler", "数字类型"]
---

<span id="numeric-type-handlers" />

# 数字类型

数字类型处理器位于 `net.hasor.dbvisitor.types.handler.number` 包中。

## 基础类型 {#primitive-types}

| 类型处理器 | Java 类型 | 作用 |
|---|---|---|
| `ByteTypeHandler` | `java.lang.Byte`, `byte` | 处理 byte 类型数据的读写 |
| `ShortTypeHandler` | `java.lang.Short`, `short` | 处理 short 类型数据的读写 |
| `IntegerTypeHandler` | `java.lang.Integer`, `int` | 处理 int 类型数据的读写 |
| `LongTypeHandler` | `java.lang.Long`, `long` | 处理 long 类型数据的读写 |
| `FloatTypeHandler` | `java.lang.Float`, `float` | 处理 float 类型数据的读写 |
| `DoubleTypeHandler` | `java.lang.Double`, `double` | 处理 double 类型数据的读写 |

## 对象类型 {#object-types}

| 类型处理器 | Java 类型 | 作用 |
|---|---|---|
| `NumberTypeHandler` | `java.lang.Number` | **只支持数据读取**，不能用于写入 |
| `BigDecimalTypeHandler` | `java.math.BigDecimal` | 处理 BigDecimal 类型数据的读写 |
| `BigIntegerTypeHandler` | `java.math.BigInteger` | 处理 BigInteger 类型数据的读写 |

## 类型转换 {#type-conversions}

| 类型处理器 | Java 类型 | 作用 |
|---|---|---|
| `IntegerAsBooleanTypeHandler` | `java.lang.Boolean`, `boolean` | 数值和布尔类型的映射，任何非零整数解析为 `true` |
| `StringAsBigDecimalTypeHandler` | `java.math.BigDecimal` | 使用 BigDecimal 类型读写数据库 string 类型，适用于超大数场景 |
| `StringAsBigIntegerTypeHandler` | `java.math.BigInteger` | 使用 BigInteger 类型读写数据库 string 类型，适用于超大数场景 |

## 特殊支持 {#special-support}

| 类型处理器 | Java 类型 | 作用 |
|---|---|---|
| `PgMoneyAsBigDecimalTypeHandler` | `java.math.BigDecimal` | 支持 PostgreSQL `money` 类型，自动处理货币符号和千分位分隔符 |
