package com.rohit.companyms.Company.DTO;

import com.rohit.companyms.Company.external.candidateInfo;

import java.util.List;

public class JobwithCandidatesDto {

    private String title;
    private String description;
    private String minSalary;
    private String maxSalary;
    private String location;
    private List<candidateInfo> candidates;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMinSalary() {
        return minSalary;
    }

    public void setMinSalary(String minSalary) {
        this.minSalary = minSalary;
    }

    public String getMaxSalary() {
        return maxSalary;
    }

    public void setMaxSalary(String maxSalary) {
        this.maxSalary = maxSalary;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<candidateInfo> getCandidates() {
        return candidates;
    }

    public void setCandidates(List<candidateInfo> candidates) {
        this.candidates = candidates;
    }
}
