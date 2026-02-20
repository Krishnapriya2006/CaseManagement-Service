package com.kce.casemangamentservices.judgement.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.kce.casemangamentservices.judgement.model.Judgement;

public interface JudgementRepository  extends MongoRepository<Judgement, String> {

    Judgement findByCaseId(String caseId);

}
