---
id: type_alias
sidebar_position: 9
title: 类型别名
description: "在 dbVisitor Mapper 文件中使用类型别名。按内置别名查询对应的 Java 类型，核对映射文件中的类型声明。"
keywords: ["dbVisitor", "类型别名", "Mapper 文件", "Mapper", "Java", "内置别名表"]
---

# 类型别名

以下是内置的类型短名称及其应对关系。

## 内置别名表 {#built-in-aliases}

| 短名称                | 具体类型                                          |
|--------------------|-----------------------------------------------|
| boolean、bool       | boolean                                       |
| bytes              | byte[]                                        |
| byte               | byte                                          |
| short              | short                                         |
| int                | int                                           |
| long               | long                                          |
| float              | float                                         |
| double             | double                                        |
| char               | char                                          |
| void               | void                                          |
| bigint             | java.math.BigInteger                          |
| decimal            | java.math.BigDecimal                          |
| number             | java.lang.Number                              |
| string             | java.lang.String                              |
| url                | java.net.URL                                  |
| uri                | java.net.URI                                  |
| map                | java.util.Map                                 |
| hashmap            | java.util.HashMap                             |
| linkedmap          | java.util.LinkedHashMap                       |
| caseinsensitivemap | net.hasor.cobble.ref.LinkedCaseInsensitiveMap  |
| date               | java.util.Date                                |
| sqldate            | java.sql.Date                                 |
| sqltime            | java.sql.Time                                 |
| sqltimestamp       | java.sql.Timestamp                            |
| offsetdatetime     | java.time.OffsetDateTime                      |
| offsettime         | java.time.OffsetTime                          |
| localdate          | java.time.LocalDate                           |
| localtime          | java.time.LocalTime                           |
| localdatetime      | java.time.LocalDateTime                       |
| monthday           | java.time.MonthDay                            |
| month              | java.time.Month                               |
| yearmonth          | java.time.YearMonth                           |
| year               | java.time.Year                                |
