package com.kce.casemangamentservices.verification.service;

import java.util.List;

import com.kce.casemangamentservices.verification.model.Verification;
public interface VerificationService {
      Verification verifyCase(Verification verification);
    List<Verification> getAll();
    List<Verification> getVerificationHistory(String caseId);

}
