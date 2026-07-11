package org.example.util;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonUtil {

    private static final ObjectMapper mapper =
            new ObjectMapper();

    public static String toJson(Object object) {

        try {

            return mapper.writerWithDefaultPrettyPrinter()
                    .writeValueAsString(object);

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

    }

}