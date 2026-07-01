package com.eightfold.parser;

import com.eightfold.model.Candidate;
import com.eightfold.model.Skill;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ResumeParser implements Parser {

    @Override
    public List<Candidate> parse(String filePath) throws Exception {

        Candidate candidate = new Candidate();

        File file = new File(filePath);

        PDDocument document = Loader.loadPDF(file);

        PDFTextStripper stripper = new PDFTextStripper();

        String text = stripper.getText(document);

        document.close();

        String[] lines = text.split("\\R");

        boolean readingSkills = false;

        for (String line : lines) {

            line = line.trim();

            if (line.isEmpty())
                continue;

            if (candidate.getFullName() == null) {
                candidate.setFullName(line);
                continue;
            }

            if (line.startsWith("Email:")) {
                candidate.getEmails().add(line.substring(6).trim());
                continue;
            }

            if (line.startsWith("Phone:")) {
                candidate.getPhones().add(line.substring(6).trim());
                continue;
            }

            if (line.equalsIgnoreCase("Skills:")) {
                readingSkills = true;
                continue;
            }

            if (line.equalsIgnoreCase("Experience:")
                    || line.equalsIgnoreCase("Education:")) {
                readingSkills = false;
                continue;
            }

            if (readingSkills) {
                Skill skill = new Skill();
                skill.setName(line);
                candidate.getSkills().add(skill);
            }
        }

        List<Candidate> candidates = new ArrayList<>();
        candidates.add(candidate);

        return candidates;
    }
}