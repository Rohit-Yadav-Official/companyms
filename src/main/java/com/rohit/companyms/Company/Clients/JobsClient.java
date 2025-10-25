package com.rohit.companyms.Company.Clients;

import com.rohit.companyms.Company.external.Job;
import com.rohit.companyms.Company.external.applicationDetails;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name ="JOBSMS")
public interface JobsClient {

        @GetMapping("/job/company")
        List<Job> findByCompanyId(@RequestParam("companyId")  Long companyId);


        @GetMapping("/job/{id}/applications")
        List<applicationDetails> getApplication(@PathVariable("id") Long id,@RequestHeader("Authorization")String authHeader);
}