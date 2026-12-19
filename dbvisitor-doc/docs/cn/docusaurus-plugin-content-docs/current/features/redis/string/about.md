---
id: about
slug: /features/redis/commands/string
sidebar_position: 0
hide_table_of_contents: true
title: String 字符串
description: "dbVisitor Redis String 字符串。选择命令查看语法、参数、返回结果与示例。执行方式见查询操作和数据写入，参数占位符见命令格式与参数。"
keywords: ["dbVisitor", "String 字符串", "Redis", "读写字符串", "条件写入", "过期与读取后删除", "GETSET"]
---

选择命令查看语法、参数、返回结果与示例。执行方式见[查询操作](../dbvisitor/query.mdx)和[数据写入](../dbvisitor/write.mdx)，参数占位符见[命令格式与参数](../basics/commands.md)。

## 读写字符串 {#read-and-write}

[SET](set.md) · [GET](get.md) · [GETSET](getset.md)<br />
[MSET](mset.md) · [MGET](mget.md)

## 条件写入 {#conditional-writes}

[SETNX](setnx.md) · [MSETNX](msetnx.md)

## 过期与读取后删除 {#expiration-and-read-and-delete}

[SETEX](setex.md) · [PSETEX](psetex.md) · [GETEX](getex.md)<br />
[GETDEL](getdel.md)

## 整数计数 {#integer-counters}

[INCR](incr.md) · [INCRBY](incrby.md)<br />
[DECR](decr.md) · [DECRBY](decrby.md)

## 追加、片段与长度 {#append-ranges-and-length}

[APPEND](append.md) · [SETRANGE](setrange.md)<br />
[GETRANGE](getrange.md) · [SUBSTR](substr.md) · [STRLEN](strlen.md)
