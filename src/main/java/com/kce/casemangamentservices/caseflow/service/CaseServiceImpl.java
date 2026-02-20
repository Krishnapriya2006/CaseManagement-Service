package com.kce.casemangamentservices.caseflow.service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.kce.casemangamentservices.caseflow.model.Case;
import com.kce.casemangamentservices.caseflow.repository.CaseRepository;
import com.kce.casemangamentservices.common.enums.CaseStatus;
@Service
public class CaseServiceImpl implements CaseService {

    @Autowired
    private CaseRepository caseRepository;

    private Authentication getAuth() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    private String getLoggedInEmail() {
        return getAuth().getName();
    }

    private boolean hasRole(String role) {
        return getAuth().getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_" + role));
    }

    // ================= FILE CASE =================
    @Override
    public Case fileCase(Case caseData) {

        if (!hasRole("USER")) {
            throw new AccessDeniedException("Only USER can file case");
        }

        caseData.setCaseCnr("CN-" + UUID.randomUUID());
        caseData.setStatus(CaseStatus.FILED);
        caseData.setCreatedAt(LocalDateTime.now());

        // NEVER trust frontend
        caseData.setUserEmail(getLoggedInEmail());

        return caseRepository.save(caseData);
    }

    // ================= APPROVE =================
    @Override
    public Case approveCase(String caseId) {

        if (!hasRole("CLERK")) {
            throw new AccessDeniedException("Only CLERK can approve cases");
        }

        Case caseData = caseRepository.findById(caseId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Case not found"));

        caseData.setStatus(CaseStatus.VERIFIED);

        return caseRepository.save(caseData);
    }

    // ================= REJECT =================
    @Override
    public Case rejectCase(String caseId) {

        if (!hasRole("CLERK")) {
            throw new AccessDeniedException("Only CLERK can reject cases");
        }

        Case caseData = caseRepository.findById(caseId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Case not found"));

        caseData.setStatus(CaseStatus.REJECTED);

        return caseRepository.save(caseData);
    }

    // ================= USER CASES =================
    @Override
    public List<Case> getCasesByUser(String email) {

        if (!hasRole("USER")) {
            throw new AccessDeniedException("Only USER can view user cases");
        }

        return caseRepository.findByUserEmail(getLoggedInEmail());
    }

    // ================= LAWYER CASES =================
    @Override
    public List<Case> getCasesByLawyer(String email) {

        if (!hasRole("LAWYER")) {
            throw new AccessDeniedException("Only LAWYER can view lawyer cases");
        }

        return caseRepository.findByLawyerEmail(getLoggedInEmail());
    }

    // ================= JUDGE CASES =================
    @Override
    public List<Case> getCasesByJudge(String email) {

        if (!hasRole("JUDGE")) {
            throw new AccessDeniedException("Only JUDGE can view judge cases");
        }

        return caseRepository.findByJudgeEmail(getLoggedInEmail());
    }
}
