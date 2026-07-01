package com.eightfold.parser;

import com.eightfold.mapper.CandidateMapper;
import com.eightfold.model.Candidate;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class CsvParser implements Parser {

    @Override
    public List<Candidate> parse(String filePath) throws Exception {

        Reader reader = new FileReader(filePath);

        org.apache.commons.csv.CSVParser csvParser = CSVFormat.DEFAULT
                .builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .build()
                .parse(reader);

        List<Candidate> candidates = new ArrayList<>();

        CandidateMapper mapper = new CandidateMapper();

        for (CSVRecord record : csvParser) {
            Candidate candidate = mapper.fromCsvRecord(record);
            candidates.add(candidate);
        }

        reader.close();

        return candidates;
    }
}