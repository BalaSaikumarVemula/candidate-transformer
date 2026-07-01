package com.eightfold.model;

import java.util.ArrayList;
import java.util.List;

public class Skill {

    private String name;
    private double confidence;
    private List<String> sources = new ArrayList<>();

    public Skill() {
    }

    public Skill(String name, double confidence, List<String> sources) {
        this.name = name;
        this.confidence = confidence;
        this.sources = sources;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getConfidence() {
        return confidence;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public List<String> getSources() {
        return sources;
    }

    public void setSources(List<String> sources) {
        this.sources = sources;
    }
}