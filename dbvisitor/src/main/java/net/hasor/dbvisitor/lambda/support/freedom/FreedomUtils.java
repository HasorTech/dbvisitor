/*
 * Copyright 2015-2022 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0.
 * See the LICENSE.txt file for the full license.
 * https://www.apache.org/licenses/LICENSE-2.0
 */
package net.hasor.dbvisitor.lambda.support.freedom;
import java.util.WeakHashMap;
import net.hasor.cobble.BeanUtils;
import net.hasor.cobble.StringUtils;
import net.hasor.dbvisitor.mapping.def.ColumnDef;
import net.hasor.dbvisitor.mapping.def.ColumnMapping;
import net.hasor.dbvisitor.types.TypeHandler;
import net.hasor.dbvisitor.types.TypeHandlerRegistry;

class FreedomUtils {
    private static final TypeHandler<?>                     DEFAULT_TYPE_HANDLER = TypeHandlerRegistry.DEFAULT.getDefaultTypeHandler();
    private static final Class<?>                           DEFAULT_JAVA_TYPE    = Object.class;
    private static final int                                DEFAULT_JDBC_TYPE    = TypeHandlerRegistry.toSqlType(DEFAULT_JAVA_TYPE);
    private static final WeakHashMap<String, ColumnMapping> forMapKey            = new WeakHashMap<>();

    public static ColumnMapping initOrGetMapMapping(String mapKey, boolean toCamelCase) {
        return forMapKey.computeIfAbsent(mapKey + "$$$" + toCamelCase, s -> {
            String colName = mapKey;
            if (toCamelCase) {
                colName = StringUtils.humpToLine(mapKey);
            }
            return new ColumnDef(colName, s, DEFAULT_JDBC_TYPE, DEFAULT_JAVA_TYPE, DEFAULT_TYPE_HANDLER, BeanUtils.createMapPropertyFunc(s));
        });
    }
}
