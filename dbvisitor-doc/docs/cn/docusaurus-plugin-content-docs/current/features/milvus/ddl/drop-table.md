---
id: drop-table
sidebar_position: 6
title: DROP TABLE
description: "dbVisitor Milvus DROP TABLE。对象名使用 SQL 标识符，不能用值参数代替。"
keywords: ["dbVisitor", "DROP TABLE", "Milvus", "dropCollection", "删除表", "SQL"]
---

:::info[说明]
对应 SDK 方法：`dropCollection`。
:::

## 删除表 {#drop-table}

```text
DROP TABLE [IF EXISTS] table_name;
```

对象名使用 SQL 标识符，不能用值参数代替。操作成功返回更新计数 0。
