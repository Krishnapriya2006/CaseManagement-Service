package com.kce.casemangamentservices.caseflow.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kce.casemangamentservices.caseflow.model.Case;
import com.kce.casemangamentservices.caseflow.service.CaseService;
@RestController
@RequestMapping("/api/cases")
@CrossOrigin
public class CaseController {

    @Autowired
    private CaseService caseService;

    // USER files case
    @PostMapping
    public Case fileCase(@RequestBody Case caseData) {
        return caseService.fileCase(caseData);
    }

    // CLERK approves case
    @PutMapping("/approve/{caseId}")
    public Case approveCase(@PathVariable String caseId) {
        return caseService.approveCase(caseId);
    }

    // CLERK rejects case
    @PutMapping("/reject/{caseId}")
    public Case rejectCase(@PathVariable String caseId) {
        return caseService.rejectCase(caseId);
    }

    // USER dashboard
    @GetMapping("/user/{email}")
    public List<Case> getUserCases(@PathVariable String email) {
        return caseService.getCasesByUser(email);
    }

    // LAWYER dashboard
    @GetMapping("/lawyer/{email}")
    public List<Case> getLawyerCases(@PathVariable String email) {
        return caseService.getCasesByLawyer(email);
    }

    // JUDGE dashboard
    @GetMapping("/judge/{email}")
    public List<Case> getJudgeCases(@PathVariable String email) {
        return caseService.getCasesByJudge(email);
    }


}
