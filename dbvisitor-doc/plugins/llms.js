/*
 * Copyright 2015-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0.
 * See the LICENSE.txt file for the full license.
 * https://www.apache.org/licenses/LICENSE-2.0
 */
const {readFile} = require('node:fs/promises');
const path = require('node:path');
const {replaceVariables} = require('./projectVars.js');

module.exports = async function overview(context, base) {
    const {unified} = await import('unified');
    const {default: parse} = await import('remark-parse');
    const {default: gfm} = await import('remark-gfm');
    const {default: stringify} = await import('remark-stringify');
    const md = unified().use(parse).use(gfm, {tablePipeAlign: false}).use(stringify, {bullet: '-'});
    const summary = await readOverview(context, 'guides/overview.mdx', md, base);
    return md.stringify(summary).trim();
};

async function readOverview({siteDir, siteConfig, i18n}, overview, markdown, base) {
    const directory = 'docs/' + i18n.localeConfigs[i18n.currentLocale].path + '/docusaurus-plugin-content-docs/current';
    const file = path.join(siteDir, directory, overview);
    const source = replaceVariables(await readFile(file, 'utf8'));
    const sections = [...source.matchAll(/\{\/\* llms:start \*\/\}([\s\S]*?)\{\/\* llms:end \*\/\}/g)];
    if (sections.length !== 1) {
        throw new Error('Expected one llms summary in ' + file);
    }
    const tree = markdown.parse(sections[0][1]);
    function resolveLinks(node) {
        if (['link', 'definition'].includes(node.type) && !/^(?:[a-z]+:|\/\/|#)/i.test(node.url)) {
            if (node.url.startsWith('/')) {
                node.url = new URL(node.url, siteConfig.url).href;
            } else {
                const target = new URL(node.url, 'https://docs.invalid/' + overview);
                const documentPath = target.pathname.slice(1).replace(/\.mdx?$/, '').replace(/\/index$/, '/');
                node.url = new URL('docs/' + documentPath, base).href + target.search + target.hash;
            }
        }
        for (const child of node.children ?? []) {
            resolveLinks(child);
        }
    }
    resolveLinks(tree);
    return tree;
}
