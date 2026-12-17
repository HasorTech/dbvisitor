# dbVisitor 文档

[在线文档](https://www.hasor.net/dbvisitor/) · [中文源码](docs/cn/docusaurus-plugin-content-docs/current/) · [英文源码](docs/en/docusaurus-plugin-content-docs/current/) · [配套示例](../dbvisitor-example/)

## 本地预览与构建

使用 Node.js 20+ 和 npm，在本目录执行以下命令。

```sh
npm ci
npm run start:alone
```

| 模式 | 本地预览 | 构建中英文站点 | 发布配置 |
| --- | --- | --- | --- |
| 独立站 | `npm run start:alone` | `npm run build:alone` | `sites.dbvisitor` |
| 门户子站 | `npm run start:portal` | `npm run build:portal` | `sites.portal` |

## 内容维护

- 在 [package.json](package.json) 中更新 `version` 和 `lastReleaseTime`。正文、代码和链接可引用 `@project.lastReleaseVer@` 和 `@project.lastReleaseTime@`。修改后重启预览或重新构建。
- 构建时自动生成各语言的 `llms.txt`。修改摘要时，编辑对应语言 `guides/overview.mdx` 中 `llms:start` 与 `llms:end` 之间的正文。
- 博客源码和配图由门户工程 `www` 维护。

## 发布到 OSS 并刷新 CDN

需要 Python 3、venv 和 pip。

### 配置 `~/.hasor-docs-deploy.json`

参照 [oss-config.sample.json](oss-config.sample.json) 填写 AccessKey、OSS 目标和 CDN 地址。独立站使用 `sites.dbvisitor`，门户子站使用 `sites.portal`。已有配置时只合并所需条目，保留其他站点。

建议执行 `chmod 600 ~/.hasor-docs-deploy.json`，请勿提交密钥。可用 `HASOR_DOCS_DEPLOY_CONFIG` 指定其他配置文件。

### 验证与发布

先选择目标并验证构建产物和发布清单。

```sh
./deploy.sh --mode portal --dry-run
./deploy.sh --mode alone --dry-run
```

确认目标后，仅对选定的命令去掉 `--dry-run`。正式发布会复用或创建 `~/.cache/hasor/website/dbvisitor/` 虚拟环境，构建站点、上传文件并提交 CDN 刷新。`--dry-run` 和 `--help` 均跳过虚拟环境准备。

上传会覆盖同名文件，保留远端旧文件。跨机器发布同一目标时需串行执行。更多选项见 `./deploy.sh --help`。
