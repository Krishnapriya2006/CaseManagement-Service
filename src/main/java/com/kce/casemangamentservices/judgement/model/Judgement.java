package com.kce.casemangamentservices.judgement.model;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection = "judgements")
public class Judgement {

    @Id
    private String id;

    private String caseId;
    private String caseCnr;

    private String judgeEmail;

    private String documentId;   // from Document Service

    private String summary;
   
    private String userEmail;


    private LocalDateTime issuedAt;
   
    private String issuedBy;

    // GETTERS & SETTERS

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCaseId() { return caseId; }
    public void setCaseId(String caseId) { this.caseId = caseId; }

    public String getCaseCnr() { return caseCnr; }
    public void setCaseCnr(String caseCnr) { this.caseCnr = caseCnr; }

    public String getJudgeEmail() { return judgeEmail; }
    public void setJudgeEmail(String judgeEmail) { this.judgeEmail = judgeEmail; }

    public String getDocumentId() { return documentId; }
    public void setDocumentId(String documentId) { this.documentId = documentId; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public LocalDateTime getIssuedAt() { return issuedAt; }
    public void setIssuedAt(LocalDateTime issuedAt) { this.issuedAt = issuedAt; }

  public String getIssuedBy() {
    return issuedBy;
    }

    public void setIssuedBy(String issuedBy) {
    this.issuedBy = issuedBy;
    }

    public String getUserEmail() {
    return userEmail;
    }

    public void setUserEmail(String userEmail) {
    this.userEmail = userEmail;
    }


}
