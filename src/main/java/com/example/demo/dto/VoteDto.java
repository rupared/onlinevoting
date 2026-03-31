package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;

public class VoteDto {
    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Candidate ID is required")
    private Long candidateId;

    public VoteDto() {
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(Long candidateId) {
        this.candidateId = candidateId;
    }
}
