// Licensed under the Apache License, Version 2.0. See LICENSE.txt.
const {themes} = require('prism-react-renderer');
const ecosystem = require('./hasor-tech/config');
const {onlineOrigins} = require('./hasor-tech/routes');
const {replaceVariables} = require('./plugins/projectVars');

module.exports = ecosystem({
    title: 'dbVisitor',
    tagline: 'Java 数据库开发工具',
    url: process.env.DOCS_URL || onlineOrigins.dbvisitor,
    baseUrl: process.env.DOCS_BASE_URL || '/',
    favicon: 'img/favicon/dbvisitor.svg',
    organizationName: 'HasorTech',
    projectName: 'dbvisitor',
    onBrokenLinks: 'throw',
    onBrokenAnchors: 'throw',
    markdown: {
        preprocessor: ({fileContent}) => replaceVariables(fileContent),
        parseFrontMatter: ({filePath, fileContent, defaultParseFrontMatter}) => defaultParseFrontMatter({
            filePath,
            fileContent: replaceVariables(fileContent),
        }),
        hooks: {onBrokenMarkdownLinks: 'throw', onBrokenMarkdownImages: 'throw'},
    },
    i18n: {defaultLocale: 'zh-cn', locales: ['zh-cn', 'en']},
    presets: [['classic', {
        blog: false,
        docs: {
            path: 'docs/cn/docusaurus-plugin-content-docs/current',
            sidebarPath: require.resolve('./sidebars.js'),
            async sidebarItemsGenerator({defaultSidebarItemsGenerator, ...args}) {
                const items = await defaultSidebarItemsGenerator(args);
                // The overview is the landing page of the differences category.
                return args.item.dirName === 'features'
                    ? items.filter(item => !(item.type === 'doc' && item.id === 'features/overview'))
                    : items;
            },
            editLocalizedFiles: true,
            editUrl: 'https://gitee.com/hasortech/dbvisitor/blob/main/dbvisitor-doc/',
        },
        theme: {customCss: require.resolve('./src/css/custom.css')},
    }]],
    themes: [[require.resolve('@easyops-cn/docusaurus-search-local'), {
        hashed: true,
        language: ['en', 'zh'],
        indexBlog: false,
        indexPages: true,
    }]],
    themeConfig: {
        colorMode: {defaultMode: 'light', disableSwitch: true, respectPrefersColorScheme: false},
        prism: {theme: themes.github, additionalLanguages: ['java', 'sql', 'bash', 'diff', 'json']},
        footer: {copyright: `Copyright © ${new Date().getFullYear()} dbVisitor. Built with Docusaurus.`},
    },
}, 'dbvisitor');
