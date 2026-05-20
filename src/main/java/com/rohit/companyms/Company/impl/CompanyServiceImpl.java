package com.rohit.companyms.Company.impl;

import com.rohit.companyms.Company.Clients.CandidateClients;
import com.rohit.companyms.Company.Clients.JobsClient;
import com.rohit.companyms.Company.Clients.paTaskClient;
import com.rohit.companyms.Company.Company;
import com.rohit.companyms.Company.CompanyRepository;
import com.rohit.companyms.Company.CompanyService;
import com.rohit.companyms.Company.DTO.JobwithCandidatesDto;
import com.rohit.companyms.Company.DTO.TaskswithSubmissionDTO;
import com.rohit.companyms.Company.Mapper.JobwithCandidateMapper;
import com.rohit.companyms.Company.Mapper.taskwithSubmissionMapper;
import com.rohit.companyms.Company.external.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.http.HttpHeaders;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;




@Service
public class CompanyServiceImpl implements CompanyService {

    private final String uploadDir = "/Users/yadavrohit/Desktop/companyms/src/main/java/com/rohit/companyms/Company/util/";
    private final CompanyRepository companyRepository;
     CandidateClients candidateClients;
    private JobsClient jobsClient;
    private paTaskClient taskClient;

    public CompanyServiceImpl(CompanyRepository companyRepository, JobsClient jobsClient, CandidateClients candidateClients, paTaskClient taskClient) {
        this.companyRepository = companyRepository;
        this.jobsClient = jobsClient;
        this.candidateClients = candidateClients;
        this.taskClient = taskClient;

    }

    @Override
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    @Override
    public boolean updateCompany(Company company, Long id) {
        Optional<Company> optionalCompany = companyRepository.findById(id);
        if (optionalCompany.isPresent()) {
            companyRepository.save(company);
            return true;
        }
        return false;
    }

    @Override
    public void addCompany(Company company) {
        companyRepository.save(company);
    }

    @Override
    public Optional<Company> findCompanyById(Long id) {
        return companyRepository.findById(id);
    }


    //upload company logo , or bg
    @Override
    public void uploadFile(Long companyId, MultipartFile file, String type) throws IllegalArgumentException, IOException {
        // Validate file type
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is empty or not provided.");
        }

        String originalFileName = file.getOriginalFilename();
        if (originalFileName == null || originalFileName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid file. File name is missing.");
        }

        // Check file extension based on type
        if ("image".equalsIgnoreCase(type)) {
            if (!originalFileName.toLowerCase().endsWith(".jpg") && !originalFileName.toLowerCase().endsWith(".jpeg")) {
                throw new IllegalArgumentException("Only JPG or JPEG files are allowed for images.");
            }
        } else {
            throw new IllegalArgumentException("Invalid type. Expected 'image'.");
        }

        // Save the file to the server
        String filePath = uploadDir + type + "/" + originalFileName;

        // Create directories if not exist
        File directory = new File(uploadDir + type);
        if (!directory.exists()) {
            if (!directory.mkdirs()) {
                throw new IllegalArgumentException("Failed to create directories: " + directory.getAbsolutePath());
            }
        }

        // Save file to the specified path
        file.transferTo(new File(filePath));

        // Update the database record
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new IllegalArgumentException("Company not found with ID: " + companyId));

        if ("image".equalsIgnoreCase(type)) {
            company.setLogo(filePath);
        }

        companyRepository.save(company);
    }
    @Override
    public ResponseEntity<List<JobwithCandidatesDto>> getCompanyApplications(Long CompanyId,String authHeader){
        List<JobwithCandidatesDto> jobwithCandidatesDtos = new ArrayList<>();

        // Fetch all jobs by company ID
        List<Job> jobsByCompanyId = jobsClient.findByCompanyId(CompanyId);

        // Iterate over each job
        for (Job job : jobsByCompanyId) {
            // Create a fresh list of candidates for each job
            List<candidateInfo> candidates = new ArrayList<>();

            // Fetch applications for the current job
            List<applicationDetails> applications = jobsClient.getApplication(job.getId(), authHeader);

            // Fetch candidate info for each application
            for (applicationDetails application : applications) {
                candidateInfo candidate = candidateClients.loadUserByUsername(application.getApplicantName());


                if (candidate != null) {
                   // System.out.println(candidate.getUsername()+" ----   "+application.getApplicantName());
                    String resumePath = candidate.getResume(); // Assuming `getResumePath()` gives the resume file path
                    String jobDescription = job.getDescription(); // Assuming Job contains `getDescription()`

                    // Read the content of the resume file
                    String resumeContent = null;
                    try {
                        resumeContent = readPdf(resumePath);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    candidates.add(candidate);
                    if (resumeContent != null) {
                        // Calculate the ATS similarity score
                        double atsScore = calculateAtsScore(resumeContent, jobDescription
);
                      //  System.out.println(resumeContent);
                        System.out.println(jobDescription);
                          System.out.println(atsScore);
                        // Add candidate info and score to DTO


                    }
                }
            }

            // Map job and its candidates to DTO
            JobwithCandidatesDto jobWithCandidatesDto = JobwithCandidateMapper.mapJobwithCandidate(job, candidates);

            // Add to the result list
            jobwithCandidatesDtos.add(jobWithCandidatesDto);
        }

           return ResponseEntity.ok(jobwithCandidatesDtos);


        // Return the final result

    }

    public Long getCompanyId(String username) throws UsernameNotFoundException {

        try {
           Company company= companyRepository.findByusername(username);
           if (company != null) {
               return company.getId();
           }
           throw new UsernameNotFoundException("Company not found with username: " + username);
        }
        catch (Exception e) {
            throw new UsernameNotFoundException(e.getMessage());
        }
    }

    public String readPdf(String filePath) throws IOException {
        // Load the PDF document
        PDDocument document = PDDocument.load(new File(filePath));

        // Create a PDFTextStripper instance to extract text
        PDFTextStripper stripper = new PDFTextStripper();

        // Extract text from the document
        String text = stripper.getText(document);

        // Close the document
        document.close();

        return text;
    }
    public static double calculateAtsScore(String resumeText, String jobDescriptionText) {
        try {
            // Build the Python command with the resume and job description texts
            String command = String.format(
                    "python3 /Users/yadavrohit/Desktop/companyms/src/main/java/com/rohit/companyms/Company/impl/AtsScore.py \"%s\" \"%s\"",
                    resumeText.replace("\"", "\\\""),
                    jobDescriptionText.replace("\"", "\\\"")
            );

            // Start the process
            ProcessBuilder processBuilder = new ProcessBuilder(command.split(" "));
            processBuilder.redirectErrorStream(true); // Combine stdout and stderr
            Process process = processBuilder.start();

            // Capture the output
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            StringBuilder output = new StringBuilder();

            while ((line = reader.readLine()) != null) {
                output.append(line);
            }

            // Wait for the process to finish
            process.waitFor();

            // Parse the output to a double
            return Double.parseDouble(output.toString().trim());
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0; // Default score in case of error
        }
    }


    @Override
   public List<TaskswithSubmissionDTO>  getCompanyTaskswithSubmissions(Long CompanyId,String authHeader){

        List<TaskswithSubmissionDTO> taskswithSubmissionDTOs = new ArrayList<>();
     List<PostaTask> allTaskforaCompany= (List<PostaTask>) taskClient.getTaskByCompanyId(CompanyId,authHeader);
     for (PostaTask postaTask : allTaskforaCompany) {
       List<taskAppliedDetails>   allsubmissionsonTask = (List<taskAppliedDetails>) taskClient.getApplicationByTaskID(postaTask.getAuthorId() ,postaTask.getId(),authHeader);
        if(allsubmissionsonTask.size()>0 && allsubmissionsonTask!=null){

            TaskswithSubmissionDTO taskdto= taskwithSubmissionMapper.maptaskwithSubmission(postaTask,allsubmissionsonTask);
            taskswithSubmissionDTOs.add(taskdto);
        }
     }

     return taskswithSubmissionDTOs;


     }


}
