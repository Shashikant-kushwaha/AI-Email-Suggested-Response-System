package org.example.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.EmailPair;

import java.io.InputStream;
import java.util.List;

public class DatasetService {

    public List<EmailPair> loadEmails() {

        try {

            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream =
                    getClass().getClassLoader().getResourceAsStream("emails.json");

            return mapper.readValue(inputStream,
                    new TypeReference<List<EmailPair>>() {});

        } catch (Exception e) {

            throw new RuntimeException("Unable to load dataset", e);

        }

    }

}