package com.kce.casemangamentservices.caseflow.service;
import java.util.List;

import com.kce.casemangamentservices.caseflow.model.Case;
public interface CaseService {
     Case fileCase(Case caseData);

    Case approveCase(String caseId);

    Case rejectCase(String caseId);

    List<Case> getCasesByUser(String email);

    List<Case> getCasesByLawyer(String email);

    List<Case> getCasesByJudge(String email);
}
