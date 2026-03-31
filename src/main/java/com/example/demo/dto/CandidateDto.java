package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class CandidateDto {
    @NotBlank(message = "Candidate name is required")
    private String name;

    @NotBlank(message = "Party is required")
    private String party;

    @NotBlank(message = "Position is required")
    private String position;

    public CandidateDto() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getParty() {
        return party;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
