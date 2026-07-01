package com.eightfold.confidence;

import com.eightfold.model.Candidate;

public class ConfidenceCalculator {

    public void calculate(Candidate candidate) {

        if (candidate.getFullName() != null)
            candidate.getConfidenceScores().put("fullName", 0.95);

        if (!candidate.getEmails().isEmpty())
            candidate.getConfidenceScores().put("emails", 0.98);

        if (!candidate.getPhones().isEmpty())
            candidate.getConfidenceScores().put("phones", 0.95);

        if (candidate.getCurrentCompany() != null)
            candidate.getConfidenceScores().put("company", 0.90);

        if (candidate.getCurrentTitle() != null)
            candidate.getConfidenceScores().put("title", 0.90);

        if (!candidate.getSkills().isEmpty())
            candidate.getConfidenceScores().put("skills", 0.92);

    }
}