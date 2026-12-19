import React from 'react';
import Translate from '@docusaurus/Translate';
import styles from './tags.module.css';

export default function TagGray() {
    return <span className={styles.gray}>
        <Translate id="commons.optional">可选</Translate>
    </span>;
}
