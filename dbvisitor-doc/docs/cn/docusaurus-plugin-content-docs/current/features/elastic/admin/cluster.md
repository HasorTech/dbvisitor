---
id: cluster
sidebar_position: 4
title: 集群信息
description: "用 dbVisitor 查询 Elasticsearch 集群信息。通过 GET /_cat/nodes?v 查看节点列表，通过 GET /_cluster/health 读取集群健康状态。"
keywords: ["dbVisitor", "集群信息", "Elasticsearch", "_cat/nodes", "_cluster/health", "REST"]
---


| 命令 | 描述 | 示例 |
|---|---|---|
| `GET /_cat/...` | 获取集群信息 | `GET /_cat/nodes?v` |
| `GET /_cluster/...` | 获取集群状态 | `GET /_cluster/health` |
