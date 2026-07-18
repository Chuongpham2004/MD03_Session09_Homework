package org.example.md03_session09_homework.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.md03_session09_homework.dtos.req.CandidateApplyDTO;
import org.example.md03_session09_homework.models.Candidate;
import org.example.md03_session09_homework.services.CandidateService;
import org.example.md03_session09_homework.wrapper.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/candidates")
@RequiredArgsConstructor
public class CandidateController {
    private final CandidateService candidateService;

    @PostMapping
    public ResponseEntity<ApiResponse<Candidate>> applyForJob(@Valid @ModelAttribute CandidateApplyDTO dto) {
        Candidate savedCandidate = candidateService.applyJob(dto);
        ApiResponse<Candidate> response = new ApiResponse<>(
                "SUCCESS",
                "Nop ho so ung tuyen thanh cong",
                savedCandidate
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
