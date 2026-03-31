package com.example.demo.service;

import com.example.demo.dto.CandidateDto;
import com.example.demo.model.Candidate;
import com.example.demo.repository.CandidateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    public Candidate addCandidate(CandidateDto candidateDto) {
        Candidate candidate = new Candidate();
        candidate.setName(candidateDto.getName());
        candidate.setParty(candidateDto.getParty());
        candidate.setPosition(candidateDto.getPosition());
        return candidateRepository.save(candidate);
    }
}
