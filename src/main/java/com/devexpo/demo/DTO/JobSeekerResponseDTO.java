package com.devexpo.demo.DTO;

public class JobSeekerResponseDTO {
     Integer seekerId;

    public JobSeekerResponseDTO(Integer seekerId) {
        this.seekerId = seekerId;
    }

    public Integer getSeekerId() {
        return seekerId;
    }
}
