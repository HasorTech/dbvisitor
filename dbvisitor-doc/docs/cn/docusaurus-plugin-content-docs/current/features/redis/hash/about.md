---
id: about
slug: /features/redis/commands/hash
sidebar_position: 0
hide_table_of_contents: true
title: Hash 散列
description: "dbVisitor Redis Hash 散列。选择命令查看语法、参数、返回结果与示例。执行方式见查询操作和数据写入，参数占位符见命令格式与参数。"
keywords: ["dbVisitor", "Hash 散列", "Redis", "字段读写", "字段查询与遍历", "字段计数", "HSET"]
---

选择命令查看语法、参数、返回结果与示例。执行方式见[查询操作](../dbvisitor/query.mdx)和[数据写入](../dbvisitor/write.mdx)，参数占位符见[命令格式与参数](../basics/commands.md)。

## 字段读写 {#read-and-write-fields}

[HSET](hset.md) · [HSETNX](hsetnx.md) · [HMSET](hmset.md)<br />
[HGET](hget.md) · [HMGET](hmget.md) · [HGETALL](hgetall.md) · [HDEL](hdel.md)

## 字段查询与遍历 {#inspect-and-scan-fields}

[HEXISTS](hexists.md) · [HLEN](hlen.md) · [HSTRLEN](hstrlen.md)<br />
[HKEYS](hkeys.md) · [HVALS](hvals.md) · [HRANDFIELD](hrandfield.md) · [HSCAN](hscan.md)

## 字段计数 {#field-counters}

[HINCRBY](hincrby.md)

## 设置字段过期 {#set-field-expiration}

[HEXPIRE](hexpire.md) · [HPEXPIRE](hpexpire.md)<br />
[HEXPIREAT](hexpireat.md) · [HPEXPIREAT](hpexpireat.md)

## 查询与移除字段过期 {#inspect-and-remove-field-expiration}

[HTTL](httl.md) · [HPTTL](hpttl.md)<br />
[HEXPIRETIME](hexpiretime.md) · [HPEXPIRETIME](hpexpiretime.md) · [HPERSIST](hpersist.md)
