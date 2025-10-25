package com.rohit.companyms.Company;

import com.rohit.companyms.Company.Clients.CycleBrakerClient;
import com.rohit.companyms.Company.DTO.JobwithCandidatesDto;
import com.rohit.companyms.Company.DTO.TaskswithSubmissionDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/company")

public class CompanyController {

       @Autowired
       CycleBrakerClient cycleBrakerClient;

    private CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }
    @PreAuthorize("hasRole('ROLE_COMPANY')")
   @GetMapping
    public ResponseEntity<List<Company>> getAllCompany() {
        try{
        return new ResponseEntity<>( companyService.getAllCompanies(), HttpStatus.OK);
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body(new ArrayList<>());
        }
       // return new ResponseEntity<>( new ArrayList<>(), HttpStatus.S);
   }

   @GetMapping ("/{id}")
   public Optional<Company> getCompanyById(@PathVariable Long id) {
     return  companyService.findCompanyById(id);

   }
   @GetMapping("/{CompanyId}/applications")
   public ResponseEntity<List<JobwithCandidatesDto>> getCompanyApplications(@PathVariable Long CompanyId, @RequestHeader("Authorization") String authHeader) {
       if (authHeader == null || !authHeader.startsWith("Bearer ")) {
           return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ArrayList<JobwithCandidatesDto>());
       }


       String token = authHeader.substring(7);


       Long authenticatedCompanyId = cycleBrakerClient.getIdByToken(token);

       if (!authenticatedCompanyId.equals(CompanyId)) {
           return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new ArrayList<JobwithCandidatesDto>());
       }

       return companyService.getCompanyApplications(CompanyId,authHeader);
   }


   @GetMapping("/task/{CompanyId}/applications")
   public ResponseEntity<List<TaskswithSubmissionDTO>> getCompanyTaskswithSubmissions (@PathVariable ("CompanyId") Long CompanyId, @RequestHeader("Authorization") String authHeader){


        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return  new ResponseEntity<>(HttpStatus.UNAUTHORIZED);

        }
        String token = authHeader.substring(7);
        Long authenticatedCompanyId = cycleBrakerClient.getIdByToken(token);
        if (!authenticatedCompanyId.equals(CompanyId)) {
            return  new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

       return (ResponseEntity<List<TaskswithSubmissionDTO>>) companyService.getCompanyTaskswithSubmissions(CompanyId,authHeader);



   }




   @GetMapping("/companyId")
   public  Long getCompanyId(@RequestParam("username") String username) {
        return companyService.getCompanyId(username);
   }





   @PutMapping("/{id}")
   public ResponseEntity<String> updateCompany( @RequestBody Company company,@PathVariable Long id, @RequestHeader("Authorization") String authHeader){
       if (authHeader == null || !authHeader.startsWith("Bearer ")) {
           return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
       }


       String token = authHeader.substring(7);


       Long authenticatedCompanyId = cycleBrakerClient.getIdByToken(token);


       if (!authenticatedCompanyId.equals(id)) {
           return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Unauthorized");
       }
       boolean update= companyService.updateCompany(company,id);
       if(update) {
           return new ResponseEntity<>("company updated", HttpStatus.OK);
       }
       return new ResponseEntity<>("company not updated", HttpStatus.NOT_FOUND);
   }
    @PreAuthorize("hasRole('ROLE_COMPANY')")
   @PostMapping()
    public ResponseEntity<String> addCompany(@RequestBody Company company){
        companyService.addCompany(company);
        return new ResponseEntity<>("company added", HttpStatus.CREATED);

   }
    @PreAuthorize("hasRole('ROLE_COMPANY')")
    @PostMapping("/{id}/upload")
    public ResponseEntity<String> uploadFile(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") String type,
            @RequestHeader("Authorization") String authHeader) {
        try {
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
            }

            String token = authHeader.substring(7);


            Long authenticatedCompanyId = cycleBrakerClient.getIdByToken(token);


            if (!authenticatedCompanyId.equals(id)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Unauthorized");
            }
            companyService.uploadFile(id, file, type);
            return ResponseEntity.ok("File uploaded successfully");
        } catch (IllegalArgumentException | IOException e) {
            return ResponseEntity.badRequest().body("Invalid file: " + e.getMessage());
        }
    }

}

