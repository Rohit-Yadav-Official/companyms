package com.rohit.companyms.Company.Clients;


import com.rohit.companyms.Company.external.candidateInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name ="FETCHUSER")
public interface CandidateClients {

    @GetMapping("/api/user")
     candidateInfo loadUserByUsername(@RequestParam("username") String username);

}
