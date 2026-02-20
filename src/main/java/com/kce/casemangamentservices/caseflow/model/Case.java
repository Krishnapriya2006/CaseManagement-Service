package com.kce.casemangamentservices.caseflow.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.kce.casemangamentservices.common.enums.CaseStatus;

@Document(collection="cases")
public class Case {
    
   
    @Id
    private String id;

    private String caseCnr;

    private String caseType;
    private String courtName;
    private String matter;
    private String description;

    private LocalDate filingDate;

    private String petitioner;
    private String respondent;

    private String lawyerName;
    private String lawyerEmail;

    private String judgeEmail;
    private String userEmail;

    private String createdByUserEmail;

    private CaseStatus status;

    private LocalDateTime createdAt;

    // GETTERS & SETTERS

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCaseCnr() { return caseCnr; }
    public void setCaseCnr(String caseCnr) { this.caseCnr = caseCnr; }

    public String getCaseType() { return caseType; }
    public void setCaseType(String caseType) { this.caseType = caseType; }

    public String getCourtName() { return courtName; }
    public void setCourtName(String courtName) { this.courtName = courtName; }

    public String getMatter() { return matter; }
    public void setMatter(String matter) { this.matter = matter; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getFilingDate() { return filingDate; }
    public void setFilingDate(LocalDate filingDate) { this.filingDate = filingDate; }

    public String getPetitioner() { return petitioner; }
    public void setPetitioner(String petitioner) { this.petitioner = petitioner; }

    public String getRespondent() { return respondent; }
    public void setRespondent(String respondent) { this.respondent = respondent; }

    public String getLawyerName() { return lawyerName; }
    public void setLawyerName(String lawyerName) { this.lawyerName = lawyerName; }

    public String getLawyerEmail() { return lawyerEmail; }
    public void setLawyerEmail(String lawyerEmail) { this.lawyerEmail = lawyerEmail; }

    public String getJudgeEmail() { return judgeEmail; }
    public void setJudgeEmail(String judgeEmail) { this.judgeEmail = judgeEmail; }

    public String getCreatedByUserEmail() { return createdByUserEmail; }
    public void setCreatedByUserEmail(String createdByUserEmail) { this.createdByUserEmail = createdByUserEmail; }

    public CaseStatus getStatus() { return status; }
    public void setStatus(CaseStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
}
