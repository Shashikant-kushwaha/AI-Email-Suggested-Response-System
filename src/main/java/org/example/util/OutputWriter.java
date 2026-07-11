package org.example.util;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class OutputWriter {

    public static void save(Map<String, Object> data) {

        ObjectMapper mapper = new ObjectMapper();

        try {

            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File("output.json"), data);

            System.out.println();
            System.out.println("✅ output.json generated successfully.");

        } catch (IOException e) {

            System.out.println(e.getMessage());

        }

    }

}