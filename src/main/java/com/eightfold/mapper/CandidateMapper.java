package com.eightfold.mapper;

import com.eightfold.model.Candidate;
import org.apache.commons.csv.CSVRecord;

public class CandidateMapper {

    public Candidate fromCsvRecord(CSVRecord record) {

        Candidate candidate = new Candidate();

        candidate.setCandidateId(record.get("candidate_id"));
        candidate.setFullName(record.get("full_name"));

        candidate.getEmails().add(record.get("email"));
        candidate.getPhones().add(record.get("phone"));

        candidate.setCurrentCompany(record.get("current_company"));
        candidate.setCurrentTitle(record.get("title"));

        return candidate;
    }
}