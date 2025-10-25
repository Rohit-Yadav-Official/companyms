package com.rohit.companyms.Company.DTO;
import com.rohit.companyms.Company.external.taskAppliedDetails;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.util.Date;
import java.util.List;


public class TaskswithSubmissionDTO {

    private String TaskTitle;
    private String TaskDescription;

    @Enumerated(EnumType.STRING)
    private Status Taskstatus;
    private String TaskBounty;
    private Date TaskCreationDate;
    private Long noOfSubmissions;
    private List<taskAppliedDetails>  submissionDetails;


    public enum  Status {
        OPEN,  CLOSED
    }

    public String getTaskTitle() {
        return TaskTitle;
    }

    public void setTaskTitle(String taskTitle) {
        TaskTitle = taskTitle;
    }

    public String getTaskDescription() {
        return TaskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        TaskDescription = taskDescription;
    }

    public Status getTaskstatus() {
        return Taskstatus;
    }

    public void setTaskstatus(Status taskstatus) {
        Taskstatus = taskstatus;
    }

    public String getTaskBounty() {
        return TaskBounty;
    }

    public void setTaskBounty(String taskBounty) {
        TaskBounty = taskBounty;
    }

    public Date getTaskCreationDate() {
        return TaskCreationDate;
    }

    public void setTaskCreationDate(Date taskCreationDate) {
        TaskCreationDate = taskCreationDate;
    }

    public Long getNoOfSubmissions() {
        return noOfSubmissions;
    }

    public void setNoOfSubmissions(Long noOfSubmissions) {
        this.noOfSubmissions = noOfSubmissions;
    }

    public List<taskAppliedDetails> getSubmissionDetails() {
        return submissionDetails;
    }

    public void setSubmissionDetails(List<taskAppliedDetails> submissionDetails) {
        this.submissionDetails = submissionDetails;
    }
}
