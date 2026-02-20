package com.kce.casemangamentservices.verification.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.kce.casemangamentservices.caseflow.model.Case;
import com.kce.casemangamentservices.caseflow.repository.CaseRepository;
import com.kce.casemangamentservices.common.enums.CaseStatus;
import com.kce.casemangamentservices.notification.model.Notification;
import com.kce.casemangamentservices.notification.service.NotificationService;
import com.kce.casemangamentservices.verification.model.Verification;
import com.kce.casemangamentservices.verification.repository.VerificationRepository;

@Service
public class VerificationServiceImpl implements VerificationService {

    @Autowired
    private VerificationRepository verificationRepository;

    @Autowired
    private CaseRepository caseRepository;

    @Autowired
    private NotificationService notificationService;

    @Override
    public Verification verifyCase(Verification verification) {

        // 1. Get logged-in user from JWT
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String clerkEmail = auth.getName(); // comes from JWT

        // Optional but recommended: verify role
        String role = auth.getAuthorities().iterator().next().getAuthority();
        if (!role.equals("ROLE_CLERK")) {
            throw new RuntimeException("Only clerk can verify cases");
        }

        verification.setVerifiedBy(clerkEmail);
        verification.setVerifiedAt(LocalDateTime.now());

        Case caseData = caseRepository.findById(verification.getCaseId())
                .orElseThrow(() -> new RuntimeException("Case not found"));

        // 2. State validation
        if (!caseData.getStatus().equals(CaseStatus.FILED)) {
            throw new RuntimeException("Case must be FILED before verification");
        }

        if ("APPROVED".equalsIgnoreCase(verification.getStatus())) {

            caseData.setStatus(CaseStatus.VERIFIED);

            Notification n = new Notification();
            n.setEmail(caseData.getCreatedByUserEmail());
            n.setRole("USER");
            n.setCaseId(caseData.getId());
            n.setCaseCnr(caseData.getCaseCnr());
            n.setTitle("Case Verified");
            n.setMessage("Your case has been approved by clerk.");

            notificationService.sendNotification(n);

        } else if ("REJECTED".equalsIgnoreCase(verification.getStatus())) {

            caseData.setStatus(CaseStatus.REJECTED);

            Notification n = new Notification();
            n.setEmail(caseData.getCreatedByUserEmail());
            n.setRole("USER");
            n.setCaseId(caseData.getId());
            n.setCaseCnr(caseData.getCaseCnr());
            n.setTitle("Case Rejected");
            n.setMessage("Your case has been rejected. Please check remarks.");

            notificationService.sendNotification(n);

        } else {
            throw new RuntimeException("Invalid verification status");
        }

        caseRepository.save(caseData);

        return verificationRepository.save(verification);
    }

    // ✅ ADD THIS (missing implementation)
    @Override
    public List<Verification> getAll() {
        return verificationRepository.findAll();
    }

    @Override
    public List<Verification> getVerificationHistory(String caseId) {
        return verificationRepository.findByCaseId(caseId);
    }
}
