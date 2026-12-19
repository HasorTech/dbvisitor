---
id: about
sidebar_position: 1
hide_table_of_contents: true
title: 参数传递
description: "在 dbVisitor 中按 SQL 语句选择传参方式，比较按顺序绑定的位置参数、从对象取值的命名参数和用于动态拼接条件的规则参数。"
keywords: ["dbVisitor", "JDBC", "SQL", "SqlArg", "位置参数", "命名参数", "规则传参"]
---

# 参数传递

传入查询值时，按顺序绑定或按名称取值。条件可选时，用规则控制是否生成 SQL 片段。表名和排序表达式属于 SQL 结构，应从预先定义的选项中选择。

## 使用指引 {#guide}

- [位置参数](./position)，语句中使用 “?” 标记参数，按顺序传入值；Java 数组下标从 0 开始，JDBC `PreparedStatement` 的参数索引从 1 开始。
- [名称参数](./named)，语句中使用如 `:name`、`&name` 或 `#{...}` 写法，可以将 SQL 中的参数名称化。
- [SQL 文本替换](./inject.md#binding-vs-substitution)，`${...}` 会直接拼接文本，只能插入应用白名单中的 SQL 片段。
- [规则传参](./rule)，语句中通过 `@{...}` 写法，可以借助 [规则](../rules/about) 机制，优雅的处理一些常见动态 SQL 场景。
- [接口方式](./interface)，通过接口实现方式让参数设置更加具有定制化，以满足一些特殊的场景。

## 补充说明 {#additional-notes}

- [参数选项](./options)，当语句中使用 `#{...}` 写法或者利用 `SqlArg` 类型传递参数时可以为参数指定更多选项。
- [参数符号转义](./escape)，命令中的 `?`、`:`、`&` 不是绑定参数时，如何按原样输出。
