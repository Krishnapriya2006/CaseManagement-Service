package com.kce.casemangamentservices.judgement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.kce.casemangamentservices.judgement.model.Judgement;
import com.kce.casemangamentservices.judgement.service.JudgementService;

@RestController
@RequestMapping("/api/judgements")
@CrossOrigin
public class JudgementController {

    @Autowired
    private JudgementService judgementService;

    // ✅ Judge issues judgement (NOW passes Authorization to service)
    @PostMapping("/issue")
    public Judgement issue(@RequestBody Judgement judgement,
                           @RequestHeader("Authorization") String authHeader) {
        return judgementService.issueJudgement(judgement, authHeader);
    }

    // User / Lawyer view judgement
    @GetMapping("/case/{caseId}")
    public Judgement getByCase(@PathVariable String caseId) {
        return judgementService.getJudgementByCase(caseId);
    }
}
