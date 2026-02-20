package com.kce.casemangamentservices.notification.model;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection = "notifications")
public class Notification {

    @Id
    private String id;

    private String email;       // Who receives notification
    private String role;        // USER / LAWYER / JUDGE / CLERK

    private String caseId;
    private String caseCnr;

    private String title;
    private String message;

    private boolean read;
    private String sentBy; // Who sent the notification (optional)

    private LocalDateTime createdAt;

    // GETTERS & SETTERS

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getCaseId() { return caseId; }
    public void setCaseId(String caseId) { this.caseId = caseId; }

    public String getCaseCnr() { return caseCnr; }
    public void setCaseCnr(String caseCnr) { this.caseCnr = caseCnr; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public boolean isRead() { return read; }
    public void setRead(boolean read) { this.read = read; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

  public void setSentBy(String sentBy) {
    this.sentBy = sentBy;
}


    public String getSentBy() {
        return sentBy;
    }

}
