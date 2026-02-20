package com.kce.casemangamentservices.judgement.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.kce.casemangamentservices.caseflow.model.Case;
import com.kce.casemangamentservices.caseflow.repository.CaseRepository;
import com.kce.casemangamentservices.common.clients.DocumentServiceClient;
import com.kce.casemangamentservices.common.enums.CaseStatus;
import com.kce.casemangamentservices.judgement.model.Judgement;
import com.kce.casemangamentservices.judgement.repository.JudgementRepository;

@Service
public class JudgementServiceImpl implements JudgementService {

    @Autowired
    private JudgementRepository judgementRepository;

    @Autowired
    private CaseRepository caseRepository;

    @Autowired
    private DocumentServiceClient documentClient;

    private Authentication getAuth() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized");
        }
        return auth;
    }

    private String getLoggedInEmail() {
        return getAuth().getName();
    }

    private boolean hasRole(String role) {
        return getAuth().getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_" + role));
    }

    // ================= ISSUE JUDGEMENT =================
    @Override
    @Transactional
    public Judgement issueJudgement(Judgement judgement, String authHeader) {

        // Only JUDGE can issue judgement
        if (!hasRole("JUDGE")) {
            throw new AccessDeniedException("Only JUDGE can issue judgement");
        }

        // Validate Authorization header (needed for calling document service)
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Missing Authorization Bearer token");
        }

        // 1) Validate case exists
        Case caseData = caseRepository.findById(judgement.getCaseId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Case not found"));

        // 2) Validate case state
        if (!caseData.getStatus().equals(CaseStatus.HEARING_COMPLETED)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Judgement can be issued only after hearing is completed");
        }

        // 3) Prevent duplicate judgement
        Judgement existing = judgementRepository.findByCaseId(judgement.getCaseId());
        if (existing != null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Judgement already issued for this case");
        }

        // 4) Ensure judge issuing judgement is assigned judge (if judgeEmail present)
        if (caseData.getJudgeEmail() != null &&
                !caseData.getJudgeEmail().equals(getLoggedInEmail())) {
            throw new AccessDeniedException("You are not assigned to this case");
        }

        // 5) Validate documentId
        if (judgement.getDocumentId() == null || judgement.getDocumentId().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "documentId is required");
        }

        // ✅ IMPORTANT: caseNo must match what DocumentService stored in doc.setCaseNo(caseNo)
        // If you upload judgment using caseCnr in the URL => keep getCaseCnr()
        // If you upload judgment using Mongo caseId in the URL => change to caseData.getId()
        String caseNoForDocs = caseData.getCaseCnr();

        boolean ok = documentClient.isDocumentBelongsToCase(
                caseNoForDocs,
                judgement.getDocumentId(),
                authHeader
        );

        if (!ok) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid documentId: not found under this case in Document Service");
        }

        // 6) Set server-controlled fields
        judgement.setIssuedAt(LocalDateTime.now());
        judgement.setIssuedBy(getLoggedInEmail());

        Judgement saved = judgementRepository.save(judgement);

        // 7) Update case status
        caseData.setStatus(CaseStatus.JUDGEMENT_ISSUED);
        caseRepository.save(caseData);

        return saved;
    }

    // ================= FETCH JUDGEMENT =================
    @Override
    public Judgement getJudgementByCase(String caseId) {

        Judgement judgement = judgementRepository.findByCaseId(caseId);

        if (judgement == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Judgement not found");
        }

        // Role-based visibility control
        if (hasRole("USER")) {

            Case caseData = caseRepository.findById(caseId)
                    .orElseThrow(() ->
                            new ResponseStatusException(HttpStatus.NOT_FOUND, "Case not found"));

            if (!caseData.getUserEmail().equals(getLoggedInEmail())) {
                throw new AccessDeniedException("You cannot view this judgement");
            }
        }

        return judgement;
    }
}
