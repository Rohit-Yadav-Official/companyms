package com.rohit.companyms.Company.Mapper;

import com.rohit.companyms.Company.DTO.TaskswithSubmissionDTO;
import com.rohit.companyms.Company.external.PostaTask;
import com.rohit.companyms.Company.external.taskAppliedDetails;

import java.util.List;

public class taskwithSubmissionMapper {

    public static TaskswithSubmissionDTO maptaskwithSubmission(
            PostaTask postaTask, List<taskAppliedDetails> taskAppliedDetails
    ){

        TaskswithSubmissionDTO taskswithSubmissionDTO = new TaskswithSubmissionDTO();
         taskswithSubmissionDTO.setTaskTitle(postaTask.getTitle());
         taskswithSubmissionDTO.setTaskDescription(postaTask.getDescription());
         taskswithSubmissionDTO.setTaskBounty(String.valueOf(postaTask.getBounty()));
         taskswithSubmissionDTO.setTaskCreationDate(postaTask.getCreatedAt());
         taskswithSubmissionDTO.setNoOfSubmissions(Long.valueOf(taskAppliedDetails.size()));
        taskswithSubmissionDTO.setTaskstatus(mapStatus(postaTask.getStatus()));
       taskswithSubmissionDTO.setSubmissionDetails(taskAppliedDetails);


         return taskswithSubmissionDTO;



    }

    private static TaskswithSubmissionDTO.Status mapStatus(PostaTask.Status status) {
        if (status == null) {
            return null; // Handle null case if needed
        }
        return TaskswithSubmissionDTO.Status.valueOf(status.name());
    }



}
