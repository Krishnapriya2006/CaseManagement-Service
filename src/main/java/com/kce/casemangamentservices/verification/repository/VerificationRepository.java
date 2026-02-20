package com.kce.casemangamentservices.verification.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.kce.casemangamentservices.verification.model.Verification;

public interface VerificationRepository extends MongoRepository<Verification, String> {

    List<Verification> findByCaseId(String caseId);

}
