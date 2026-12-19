---
id: buildtools
sidebar_position: 1
hide_table_of_contents: true
title: 3.1 Add Dependency
description: "Add dbVisitor from Maven Central using Maven or Gradle. Choose the module for a plain Java, Spring Boot, Solon, Hasor or Guice application."
keywords: ["dbVisitor", "Maven Central", "Gradle", "dbvisitor-spring-starter", "dbvisitor-solon-plugin", "dbvisitor-hasor", "dbvisitor-guice", "dependencies"]
---
import {projectVars as Vars} from '@site/plugins/projectVars';

export const Highlight = ({children, color}) => (
  <span style={{ backgroundColor: color, borderRadius: '2px', color: '#fff', padding: '0.2rem', }}>{children}</span>
);

# 3.1 Add Dependency

Released dbVisitor modules are available via [Maven Central](https://central.sonatype.com/search?q=dbvisitor).
Therefore, any project using dependency management tools (Apache Maven, Gradle, sbt, leiningen, Apache Ivy, etc.) can access these modules.

The latest stable dbVisitor release is: **<Highlight color="rgb(227 17 108)">{Vars.lastReleaseVer}</Highlight>**


## Choose an Integration {#choose-an-integration}

| Project type | Recommended module | Entry |
| --- | --- | --- |
| Plain Java project | `dbvisitor` | [Plain Java Projects](./with_java) |
| Spring Boot project | `dbvisitor-spring-starter` | [Spring Boot auto-configuration](./with_spring.mdx#configuration-method) |
| Spring Framework project | `dbvisitor-spring` | [Spring integration](./with_spring.mdx#configuration-method) |
| Solon project | `dbvisitor-solon-plugin` | [Solon Integration](./with_solon) |
| Hasor project | `dbvisitor-hasor` | [Hasor Integration](./with_hasor) |
| Guice project | `dbvisitor-guice` | [Guice Integration](./with_guice) |

## Apache Maven {#apache-maven}

Introduce dbVisitor in a project using Apache Maven

```xml
<dependency>
    <groupId>net.hasor</groupId>
    <artifactId>dbvisitor</artifactId>
    <version>@project.lastReleaseVer@</version>
</dependency>
```

## Gradle {#gradle}

Introduce dbVisitor in a project using Gradle

```text
// Gradle
implementation 'net.hasor:dbvisitor:@project.lastReleaseVer@'
```

## Mixing Different Versions of dbVisitor {#mixing-different-versions-of-dbvisitor}

dbVisitor cannot guarantee that different versions will work together (e.g., dbVisitor 5.3.1 and dbVisitor 6.0.0).
All dbVisitor components used in a project or service should use the same version.

## Framework Integration {#integration}

After [choosing an integration module](#choose-an-integration), follow its guide to configure the data source and Mapper scanning. See [transaction options](../search.md#database-transactions) for each framework.
