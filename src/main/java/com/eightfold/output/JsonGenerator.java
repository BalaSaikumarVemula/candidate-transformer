package com.eightfold.output;

import com.eightfold.model.Candidate;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class JsonGenerator {

    public void writeToJson(Candidate candidate,
                            List<String> fields,
                            String outputPath) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        Map<String, Object> output = new LinkedHashMap<>();

        if (fields.contains("candidateId"))
            output.put("candidateId", candidate.getCandidateId());

        if (fields.contains("fullName"))
            output.put("fullName", candidate.getFullName());

        if (fields.contains("emails"))
            output.put("emails", candidate.getEmails());

        if (fields.contains("phones"))
            output.put("phones", candidate.getPhones());

        if (fields.contains("currentCompany"))
            output.put("currentCompany", candidate.getCurrentCompany());

        if (fields.contains("currentTitle"))
            output.put("currentTitle", candidate.getCurrentTitle());

        if (fields.contains("skills"))
            output.put("skills", candidate.getSkills());

        if (fields.contains("experience"))
            output.put("experience", candidate.getExperience());

        if (fields.contains("education"))
            output.put("education", candidate.getEducation());

        if (fields.contains("confidenceScores"))
            output.put("confidenceScores",
                    candidate.getConfidenceScores());

        if (fields.contains("provenance"))
            output.put("provenance",
                    candidate.getProvenance());

        mapper.writeValue(new File(outputPath), output);
    }
}