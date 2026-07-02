package com.devexpo.demo.DTO;

public class ApplicationRequestDTO {
    Integer jobId;
     Integer seekerId;
     String status; 
      Integer resumeId; 

    public ApplicationRequestDTO() {
    }

    public ApplicationRequestDTO(Integer jobId, Integer seekerId, String status, Integer resumeId) {
        this.jobId = jobId;
        this.seekerId = seekerId;
        this.status = status;
        this.resumeId = resumeId;
    }

    public Integer getJobId() {
        return jobId;
    }

    public void setJobId(Integer jobId) {
        this.jobId = jobId;
    }

    public Integer getSeekerId() {
        return seekerId;
    }

    public void setSeekerId(Integer seekerId) {
        this.seekerId = seekerId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getResumeId() {
        return resumeId;
    }

    public void setResumeId(Integer resumeId) {
        this.resumeId = resumeId;
    }
   
     
    
     
     
}
