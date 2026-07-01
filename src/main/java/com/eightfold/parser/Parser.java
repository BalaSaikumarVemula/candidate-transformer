package com.eightfold.parser;

import com.eightfold.model.Candidate;

import java.util.List;

public interface Parser {

    List<Candidate> parse(String filePath) throws Exception;

}