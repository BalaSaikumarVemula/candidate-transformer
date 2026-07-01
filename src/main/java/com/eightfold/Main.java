package com.eightfold;

import com.eightfold.confidence.ConfidenceCalculator;
import com.eightfold.config.ConfigReader;
import com.eightfold.merger.CandidateMerger;
import com.eightfold.model.Candidate;
import com.eightfold.model.Skill;
import com.eightfold.output.JsonGenerator;
import com.eightfold.parser.CsvParser;
import com.eightfold.parser.ResumeParser;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {

            // Parse CSV
            CsvParser csvParser = new CsvParser();
            List<Candidate> csvCandidates =
                    csvParser.parse("src/main/resources/data/candidates.csv");

            // Parse Resume
            ResumeParser resumeParser = new ResumeParser();
            List<Candidate> resumeCandidates =
                    resumeParser.parse("src/main/resources/data/resume.pdf");

            // Merge candidates
            CandidateMerger merger = new CandidateMerger();
            Candidate merged =
                    merger.merge(csvCandidates.get(0), resumeCandidates.get(0));

            // Calculate confidence
            ConfidenceCalculator calculator = new ConfidenceCalculator();
            calculator.calculate(merged);

            // Print merged candidate
            System.out.println("========== MERGED CANDIDATE ==========");

            System.out.println("ID       : " + merged.getCandidateId());
            System.out.println("Name     : " + merged.getFullName());
            System.out.println("Emails   : " + merged.getEmails());
            System.out.println("Phones   : " + merged.getPhones());
            System.out.println("Company  : " + merged.getCurrentCompany());
            System.out.println("Title    : " + merged.getCurrentTitle());

            System.out.println("\nSkills:");
            for (Skill skill : merged.getSkills()) {
                System.out.println("- " + skill.getName());
            }

            System.out.println("\nConfidence Scores:");
            merged.getConfidenceScores().forEach(
                    (field, score) ->
                            System.out.println(field + " : " + score)
            );

            // Read config
            ConfigReader configReader = new ConfigReader();

            List<String> fields = configReader.getIncludedFields(
                    "src/main/resources/config/config.json"
            );

            // Generate JSON
            JsonGenerator generator = new JsonGenerator();

            generator.writeToJson(
                    merged,
                    fields,
                    "src/main/resources/output/mergedCandidate.json"
            );

            System.out.println("\nJSON generated successfully!");
            System.out.println("Output File : src/main/resources/output/mergedCandidate.json");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}