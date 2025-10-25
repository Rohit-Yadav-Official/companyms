package com.rohit.companyms.Company.Clients;


import com.rohit.companyms.Company.external.PostaTask;
import com.rohit.companyms.Company.external.taskAppliedDetails;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name ="TASKMANAGEMENTMS")
public interface paTaskClient {

    @GetMapping("/get-Applications-By-ID/{id}")
     ResponseEntity<List<taskAppliedDetails>> getApplicationByID(@PathVariable("id") Long companyid, @RequestHeader("Authorization") String authHeader);

    @GetMapping("/{id}")
     ResponseEntity<PostaTask> getTaskById(@PathVariable("id") Long id);

    @GetMapping("/{id}/TaskByCompanyId")
    ResponseEntity<List<PostaTask>> getTaskByCompanyId(@PathVariable("id") Long companyid, @RequestHeader("Authorization") String authHeader);

    @GetMapping("/get-Applications-By-TaskID/{id}")
     ResponseEntity<List<taskAppliedDetails>> getApplicationByTaskID(@RequestParam("companyId") Long companyId  , @PathVariable("id") Long Taskid, @RequestHeader("Authorization") String authHeader);






    }
