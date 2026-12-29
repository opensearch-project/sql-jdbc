/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */

package org.opensearch.jdbc.types;

import org.junit.jupiter.api.Test;

import java.sql.JDBCType;
import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OpenSearchTypeTests {

    @Test
    void testGeoPointTypeMapping() {
        OpenSearchType type = OpenSearchType.fromTypeName("geo_point");

        assertEquals(OpenSearchType.GEO_POINT, type);
        assertEquals(JDBCType.VARCHAR, type.getJdbcType());
        assertEquals(String.class.getName(), type.getJavaClassName());
    }

    @Test
    void testGeoPointValueConvertsToString() throws Exception {
        Map<String, Object> geoPoint = new LinkedHashMap<>();
        geoPoint.put("lat", 40.71);
        geoPoint.put("lon", -74.0);

        String value = TypeConverters.getInstance(JDBCType.VARCHAR)
                .convert(geoPoint, String.class, null);

        assertTrue(value.contains("lat=40.71"));
        assertTrue(value.contains("lon=-74.0"));
    }
}
