package com.kce.casemangamentservices.caseflow.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.kce.casemangamentservices.caseflow.model.Case;

public interface CaseRepository  extends MongoRepository<Case, String> {

    List<Case> findByCreatedByUserEmail(String email);

    List<Case> findByLawyerEmail(String email);

    List<Case> findByJudgeEmail(String email); 

    public List<Case> findByUserEmail(String loggedInEmail);

}
