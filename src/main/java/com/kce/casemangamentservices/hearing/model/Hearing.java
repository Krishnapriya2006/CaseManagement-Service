package com.kce.casemangamentservices.hearing.model;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.kce.casemangamentservices.common.enums.HearingStatus;
@Document(collection = "hearings")
public class Hearing {

    @Id
    private String id;

    private String caseId;
    private String caseCnr;

    private String judgeEmail;
    private String lawyerEmail;
    private String userEmail;

    private LocalDate hearingDate;
    private LocalTime hearingTime;

    private String zoomLink;

    private HearingStatus status;

    // GETTERS & SETTERS

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCaseId() { return caseId; }
    public void setCaseId(String caseId) { this.caseId = caseId; }

    public String getCaseCnr() { return caseCnr; }
    public void setCaseCnr(String caseCnr) { this.caseCnr = caseCnr; }

    public String getJudgeEmail() { return judgeEmail; }
    public void setJudgeEmail(String judgeEmail) { this.judgeEmail = judgeEmail; }

    public String getLawyerEmail() { return lawyerEmail; }
    public void setLawyerEmail(String lawyerEmail) { this.lawyerEmail = lawyerEmail; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public LocalDate getHearingDate() { return hearingDate; }
    public void setHearingDate(LocalDate hearingDate) { this.hearingDate = hearingDate; }

    public LocalTime getHearingTime() { return hearingTime; }
    public void setHearingTime(LocalTime hearingTime) { this.hearingTime = hearingTime; }

    public String getZoomLink() { return zoomLink; }
    public void setZoomLink(String zoomLink) { this.zoomLink = zoomLink; }

    public HearingStatus getStatus() { return status; }
    public void setStatus(HearingStatus status) { this.status = status; }

}
