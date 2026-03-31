package com.example.demo.controller;

import com.example.demo.dto.VoteDto;
import com.example.demo.model.Vote;
import com.example.demo.service.VotingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/votes")
public class VotingController {

    private final VotingService votingService;

    public VotingController(VotingService votingService) {
        this.votingService = votingService;
    }

    @PostMapping("/cast")
    public ResponseEntity<Vote> castVote(@Valid @RequestBody VoteDto voteDto) {
        Vote vote = votingService.castVote(voteDto);
        return new ResponseEntity<>(vote, HttpStatus.CREATED);
    }
}
