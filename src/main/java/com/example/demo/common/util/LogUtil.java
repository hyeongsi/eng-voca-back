package com.example.demo.common.util;

import tools.jackson.databind.ObjectMapper;

public class LogUtil {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static String toLogString(Object obj) {
        if (obj == null) {
            return "null";
        }

        try {
            // 기본 타입, String
            if (obj instanceof String
            || obj instanceof Number
            || obj instanceof Boolean
            || obj.getClass().isPrimitive()) {
                return obj.toString();
            }

            // 배열
            if (obj.getClass().isArray()) {
                return java.util.Arrays.deepToString((Object[]) obj);
            }

            // 그 외 객체 + JSON 문자열
            return objectMapper.writeValueAsString(obj);

        } catch (Exception e) {
            return obj.toString();
        }
    }
}
