package com.rohit.companyms.Company;
import com.rohit.companyms.Company.DTO.JobwithCandidatesDto;
import com.rohit.companyms.Company.DTO.TaskswithSubmissionDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface CompanyService {
    List<Company> getAllCompanies();
    boolean updateCompany(Company company, Long id);
    void addCompany(Company company);
    Optional<Company> findCompanyById(Long id);
   void uploadFile(Long userId, MultipartFile file, String type) throws IOException;
   ResponseEntity<List<JobwithCandidatesDto>> getCompanyApplications(Long CompanyId,String authHeader);
   Long getCompanyId(String username);
   List<TaskswithSubmissionDTO>  getCompanyTaskswithSubmissions(Long CompanyId,String authHeader);

}
