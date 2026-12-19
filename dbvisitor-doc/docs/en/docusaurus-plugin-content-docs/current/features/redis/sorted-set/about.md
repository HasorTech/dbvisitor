---
id: about
slug: /features/redis/commands/sorted-set
sidebar_position: 0
hide_table_of_contents: true
title: Sorted Set
description: "dbVisitor — Redis / Sorted Set. Choose a command for its syntax, arguments, results and example. ZADD · ZINCRBY · ZREM, ZSCORE · ZMSCORE · ZCARD."
keywords: ["dbVisitor", "Sorted Set", "Redis", "Members and Scores", "Ranks and Range Queries", "Random Reads and Scans", "ZADD"]
---

Choose a command for its syntax, arguments, results and example. See [Query Operations](../dbvisitor/query.mdx) and [Data Writes](../dbvisitor/write.mdx) for execution and [Command Format and Parameters](../basics/commands.md) for placeholders.

## Members and Scores {#members-and-scores}

[ZADD](zadd.md) · [ZINCRBY](zincrby.md) · [ZREM](zrem.md)<br />
[ZSCORE](zscore.md) · [ZMSCORE](zmscore.md) · [ZCARD](zcard.md)

## Ranks and Range Queries {#ranks-and-range-queries}

[ZRANK](zrank.md) · [ZREVRANK](zrevrank.md)<br />
[ZRANGE](zrange.md) · [ZREVRANGE](zrevrange.md) · [ZRANGESTORE](zrangestore.md)<br />
[ZRANGEBYSCORE](zrangebyscore.md) · [ZREVRANGEBYSCORE](zrevrangebyscore.md) · [ZCOUNT](zcount.md)<br />
[ZRANGEBYLEX](zrangebylex.md) · [ZREVRANGEBYLEX](zrevrangebylex.md) · [ZLEXCOUNT](zlexcount.md)

## Random Reads and Scans {#random-reads-and-scans}

[ZRANDMEMBER](zrandmember.md) · [ZSCAN](zscan.md)

## Pop Members {#pop-members}

[ZPOPMIN](zpopmin.md) · [ZPOPMAX](zpopmax.md) · [ZMPOP](zmpop.md)

## Blocking Pops {#blocking-pops}

[BZPOPMIN](bzpopmin.md) · [BZPOPMAX](bzpopmax.md) · [BZMPOP](bzmpop.md)

## Remove by Range {#remove-by-range}

[ZREMRANGEBYRANK](zremrangebyrank.md) · [ZREMRANGEBYSCORE](zremrangebyscore.md) · [ZREMRANGEBYLEX](zremrangebylex.md)

## Intersection, Union and Difference {#intersection-union-and-difference}

[ZINTER](zinter.md) · [ZINTERCARD](zintercard.md) · [ZINTERSTORE](zinterstore.md)<br />
[ZUNION](zunion.md) · [ZUNIONSTORE](zunionstore.md)<br />
[ZDIFF](zdiff.md) · [ZDIFFSTORE](zdiffstore.md)
