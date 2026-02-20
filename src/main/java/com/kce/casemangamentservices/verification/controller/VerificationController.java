package com.kce.casemangamentservices.verification.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kce.casemangamentservices.common.security.JwtUtil;
import com.kce.casemangamentservices.verification.model.Verification;
import com.kce.casemangamentservices.verification.service.VerificationService;
@RestController
@RequestMapping("/api/verification")
@CrossOrigin
public class VerificationController {

    @Autowired
    private VerificationService verificationService;

    // Clerk verifies
    @PostMapping("/verify")
    public Verification verifyCase(@RequestBody Verification verification) {
        return verificationService.verifyCase(verification);
    }
    // in VerificationController
@GetMapping("/all")
public List<Verification> all() {
    return verificationService.getAll(); // implement in service+repo
}


    // Get history
    @GetMapping("/history/{caseId}")
    public List<Verification> getHistory(@PathVariable String caseId) {
        return verificationService.getVerificationHistory(caseId);
    }
}