package com.eightfold.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ConfigReader {

    public List<String> getIncludedFields(String filePath) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        JsonNode root = mapper.readTree(new File(filePath));

        List<String> fields = new ArrayList<>();

        for (JsonNode node : root.get("includeFields")) {
            fields.add(node.asText());
        }

        return fields;
    }
}