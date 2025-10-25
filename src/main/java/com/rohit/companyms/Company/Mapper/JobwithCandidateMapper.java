package com.rohit.companyms.Company.Mapper;

import com.rohit.companyms.Company.DTO.JobwithCandidatesDto;
import com.rohit.companyms.Company.external.Job;
import com.rohit.companyms.Company.external.candidateInfo;

import java.util.List;

public class JobwithCandidateMapper {

    public static JobwithCandidatesDto mapJobwithCandidate(
            Job job, List<candidateInfo> candidateInfo
    ){



        JobwithCandidatesDto jobwithCandidatesDto = new JobwithCandidatesDto();
        jobwithCandidatesDto.setTitle(job.getTitle());
        jobwithCandidatesDto.setDescription(job.getDescription());
        jobwithCandidatesDto.setLocation(job.getLocation());
        jobwithCandidatesDto.setMaxSalary(job.getMaxSalary());
        jobwithCandidatesDto.setMinSalary(job.getMinSalary());
        jobwithCandidatesDto.setCandidates(candidateInfo);

        return jobwithCandidatesDto;
    }

}
