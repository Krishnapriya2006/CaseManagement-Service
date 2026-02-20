package com.kce.casemangamentservices.judgement.service;

import com.kce.casemangamentservices.judgement.model.Judgement;

public interface JudgementService {

    Judgement issueJudgement(Judgement judgement, String authHeader);

    Judgement getJudgementByCase(String caseId);
}
