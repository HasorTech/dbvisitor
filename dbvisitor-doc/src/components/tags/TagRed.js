import React from 'react';
import Translate from '@docusaurus/Translate';
import styles from './tags.module.css';

export default function TagRed() {
    return <span className={styles.red}>
        <Translate id="commons.required">必选</Translate>
    </span>;
}
