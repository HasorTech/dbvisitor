---
id: buildtools
sidebar_position: 1
hide_table_of_contents: true
title: 3.1 引入依赖
description: "用 Maven 或 Gradle 从 Maven Central 引入 dbVisitor，为普通 Java、Spring Boot、Solon、Hasor 或 Guice 项目选择对应的依赖模块。"
keywords: ["dbVisitor", "Maven Central", "Gradle", "dbvisitor-spring-starter", "dbvisitor-solon-plugin", "dbvisitor-hasor", "dbvisitor-guice", "依赖配置"]
---
import {projectVars as Vars} from '@site/plugins/projectVars';

export const Highlight = ({children, color}) => (
  <span style={{ backgroundColor: color, borderRadius: '2px', color: '#fff', padding: '0.2rem', }}>{children}</span>
);

# 3.1 引入依赖

dbVisitor 正式发布的模块可以通过 [Maven Central](https://central.sonatype.com/search?q=dbvisitor) 获得。
因此任何使用依赖管理工具（Apache Maven、Gradle、sbt、leiningen、Apache Ivy 等）的项目都可以访问这些模块。

dbVisitor 最新正式版本为：**<Highlight color="rgb(227 17 108)">{Vars.lastReleaseVer}</Highlight>**


## 选择接入方式 {#choose-an-integration}

| 项目类型 | 推荐模块 | 入口 |
| --- | --- | --- |
| 普通 Java 项目 | `dbvisitor` | [普通项目](./with_java) |
| Spring Boot 项目 | `dbvisitor-spring-starter` | [Spring Boot 自动配置](./with_spring.mdx#configuration-method) |
| Spring Framework 项目 | `dbvisitor-spring` | [Spring 整合](./with_spring.mdx#configuration-method) |
| Solon 项目 | `dbvisitor-solon-plugin` | [Solon 整合](./with_solon) |
| Hasor 项目 | `dbvisitor-hasor` | [Hasor 整合](./with_hasor) |
| Guice 项目 | `dbvisitor-guice` | [Guice 整合](./with_guice) |

## Apache Maven {#apache-maven}

在使用 Apache Maven 的项目中引入 dbVisitor

```xml
<dependency>
    <groupId>net.hasor</groupId>
    <artifactId>dbvisitor</artifactId>
    <version>@project.lastReleaseVer@</version>
</dependency>
```

## Gradle {#gradle}

在使用 Gradle 的项目中引入 dbVisitor

```text
// Gradle
implementation 'net.hasor:dbvisitor:@project.lastReleaseVer@'
```

## 混合 dbVisitor 不同版本 {#mixing-different-versions-of-dbvisitor}

dbVisitor 无法保证不同版本之间能够相互协同工作（例如：dbVisitor 5.3.1 和 dbVisitor 6.0.0）
在项目或服务中使用的所有 dbVisitor 组件都应使用相同的版本。

## 框架整合 {#integration}

[选好集成模块](#choose-an-integration)后，按对应指南配置数据源和 Mapper 扫描。有关各框架的事务管理，参见[事务速查](../search.md#database-transactions)。
