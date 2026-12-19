import React from 'react';
import Translate from '@docusaurus/Translate';
import styles from './tags.module.css';

export default function TagYellow() {
    return <span className={styles.yellow}>
        <Translate id="commons.optional">可选</Translate>
    </span>;
}
