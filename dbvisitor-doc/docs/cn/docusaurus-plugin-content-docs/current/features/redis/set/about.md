---
id: about
slug: /features/redis/commands/set
sidebar_position: 0
hide_table_of_contents: true
title: Set 集合
description: "dbVisitor Redis Set 集合。选择命令查看语法、参数、返回结果与示例。执行方式见查询操作和数据写入，参数占位符见命令格式与参数。"
keywords: ["dbVisitor", "Set 集合", "Redis", "成员写入与移动", "成员查询与遍历", "随机读取与弹出", "SADD"]
---

选择命令查看语法、参数、返回结果与示例。执行方式见[查询操作](../dbvisitor/query.mdx)和[数据写入](../dbvisitor/write.mdx)，参数占位符见[命令格式与参数](../basics/commands.md)。

## 成员写入与移动 {#write-and-move-members}

[SADD](sadd.md) · [SREM](srem.md) · [SMOVE](smove.md)

## 成员查询与遍历 {#read-and-scan-members}

[SISMEMBER](sismember.md) · [SMISMEMBER](smismember.md) · [SCARD](scard.md)<br />
[SMEMBERS](smembers.md) · [SSCAN](sscan.md)

## 随机读取与弹出 {#random-reads-and-pops}

[SRANDMEMBER](srandmember.md) · [SPOP](spop.md)

## 交集 {#intersection}

[SINTER](sinter.md) · [SINTERCARD](sintercard.md) · [SINTERSTORE](sinterstore.md)

## 并集与差集 {#union-and-difference}

[SUNION](sunion.md) · [SUNIONSTORE](sunionstore.md)<br />
[SDIFF](sdiff.md) · [SDIFFSTORE](sdiffstore.md)
