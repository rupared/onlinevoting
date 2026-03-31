package com.example.demo.service;

import com.example.demo.dto.VoteDto;
import com.example.demo.model.Candidate;
import com.example.demo.model.User;
import com.example.demo.model.Vote;
import com.example.demo.repository.CandidateRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.VoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VotingService {

    private final VoteRepository voteRepository;
    private final UserRepository userRepository;
    private final CandidateRepository candidateRepository;

    public VotingService(VoteRepository voteRepository, UserRepository userRepository, CandidateRepository candidateRepository) {
        this.voteRepository = voteRepository;
        this.userRepository = userRepository;
        this.candidateRepository = candidateRepository;
    }

    @Transactional
    public Vote castVote(VoteDto voteDto) {
        User user = userRepository.findById(voteDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.isHasVoted()) {
            throw new RuntimeException("User has already voted");
        }

        Candidate candidate = candidateRepository.findById(voteDto.getCandidateId())
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        // Update vote count
        candidate.setVoteCount(candidate.getVoteCount() + 1);
        candidateRepository.save(candidate);

        // Update user status
        user.setHasVoted(true);
        userRepository.save(user);

        // Record vote
        Vote vote = new Vote();
        vote.setUser(user);
        vote.setCandidate(candidate);
        
        return voteRepository.save(vote);
    }
}
