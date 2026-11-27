package com.luv2code.jobportal.entity;

public class RecruiterJobDto {

    private long totalCandidates;
    private String jobTitle;
    private Integer jobPostId;
    private JobCompany jobCompanyId;
    private JobLocation jobLocationId;

    public RecruiterJobDto(long totalCandidates, String jobTitle, Integer jobPostId, JobCompany jobCompanyId, JobLocation jobLocationId) {
        this.totalCandidates = totalCandidates;
        this.jobTitle = jobTitle;
        this.jobPostId = jobPostId;
        this.jobCompanyId = jobCompanyId;
        this.jobLocationId = jobLocationId;
    }

    public long getTotalCandidates() {
        return totalCandidates;
    }

    public void setTotalCandidates(long totalCandidates) {
        this.totalCandidates = totalCandidates;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public Integer getJobPostId() {
        return jobPostId;
    }

    public void setJobPostId(Integer jobPostId) {
        this.jobPostId = jobPostId;
    }

    public JobCompany getJobCompanyId() {
        return jobCompanyId;
    }

    public void setJobCompanyId(JobCompany jobCompanyId) {
        this.jobCompanyId = jobCompanyId;
    }

    public JobLocation getJobLocationId() {
        return jobLocationId;
    }

    public void setJobLocationId(JobLocation jobLocationId) {
        this.jobLocationId = jobLocationId;
    }
}
