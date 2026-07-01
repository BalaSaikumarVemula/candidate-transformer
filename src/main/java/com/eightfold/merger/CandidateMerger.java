package com.eightfold.merger;

import com.eightfold.model.Candidate;
import com.eightfold.model.Provenance;
import com.eightfold.model.Skill;

import java.util.HashSet;
import java.util.Set;

public class CandidateMerger {

    public Candidate merge(Candidate csvCandidate, Candidate resumeCandidate) {

        Candidate merged = new Candidate();

        // Candidate ID
        merged.setCandidateId(csvCandidate.getCandidateId());

        merged.getProvenance().add(
                new Provenance("candidateId", "CSV", "Merged"));

        // Name
        if (csvCandidate.getFullName() != null) {
            merged.setFullName(csvCandidate.getFullName());

            merged.getProvenance().add(
                    new Provenance("fullName", "CSV", "Merged"));

        } else {

            merged.setFullName(resumeCandidate.getFullName());

            merged.getProvenance().add(
                    new Provenance("fullName", "Resume", "Merged"));
        }

        // Emails
        merged.getEmails().addAll(csvCandidate.getEmails());

        for (String email : resumeCandidate.getEmails()) {
            if (!merged.getEmails().contains(email)) {
                merged.getEmails().add(email);
            }
        }

        merged.getProvenance().add(
                new Provenance("emails", "CSV + Resume", "Merged"));

        // Phones
        merged.getPhones().addAll(csvCandidate.getPhones());

        for (String phone : resumeCandidate.getPhones()) {
            if (!merged.getPhones().contains(phone)) {
                merged.getPhones().add(phone);
            }
        }

        merged.getProvenance().add(
                new Provenance("phones", "CSV + Resume", "Merged"));

        // Company
        merged.setCurrentCompany(csvCandidate.getCurrentCompany());

        merged.getProvenance().add(
                new Provenance("currentCompany", "CSV", "Merged"));

        // Title
        merged.setCurrentTitle(csvCandidate.getCurrentTitle());

        merged.getProvenance().add(
                new Provenance("currentTitle", "CSV", "Merged"));

        // Skills
        Set<String> uniqueSkills = new HashSet<>();

        for (Skill skill : csvCandidate.getSkills()) {
            merged.getSkills().add(skill);
            uniqueSkills.add(skill.getName().toLowerCase());
        }

        for (Skill skill : resumeCandidate.getSkills()) {

            if (!uniqueSkills.contains(skill.getName().toLowerCase())) {
                merged.getSkills().add(skill);
                uniqueSkills.add(skill.getName().toLowerCase());
            }
        }

        merged.getProvenance().add(
                new Provenance("skills", "Resume", "Merged"));

        return merged;
    }
}