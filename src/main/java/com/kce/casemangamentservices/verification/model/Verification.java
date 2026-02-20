package com.kce.casemangamentservices.verification.model;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection = "verifications")
public class Verification {

    @Id
    private String id;

    private String caseId;
    private String caseCnr;

    private String clerkEmail;

    private String status;  // APPROVED / REJECTED / PENDING

    private String remarks;
    private String verifiedBy;
    private LocalDateTime verifiedAt;


    // GETTERS & SETTERS

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCaseId() { return caseId; }
    public void setCaseId(String caseId) { this.caseId = caseId; }

    public String getCaseCnr() { return caseCnr; }
    public void setCaseCnr(String caseCnr) { this.caseCnr = caseCnr; }

    public String getClerkEmail() { return clerkEmail; }
    public void setClerkEmail(String clerkEmail) { this.clerkEmail = clerkEmail; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public LocalDateTime getVerifiedAt() { return verifiedAt; }
    public void setVerifiedAt(LocalDateTime verifiedAt) { this.verifiedAt = verifiedAt; }

    public String getVerifiedBy() {
        return verifiedBy;
    }

    public void setVerifiedBy(String verifiedBy) {
        this.verifiedBy = verifiedBy;
    }

}
