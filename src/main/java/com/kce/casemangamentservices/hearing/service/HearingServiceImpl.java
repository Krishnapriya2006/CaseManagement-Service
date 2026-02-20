package com.kce.casemangamentservices.hearing.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.kce.casemangamentservices.common.clients.VirtualCourtClient;
import com.kce.casemangamentservices.caseflow.model.Case;
import com.kce.casemangamentservices.caseflow.repository.CaseRepository;
import com.kce.casemangamentservices.common.enums.CaseStatus;
import com.kce.casemangamentservices.common.enums.HearingStatus;
import com.kce.casemangamentservices.hearing.model.Hearing;
import com.kce.casemangamentservices.hearing.repository.HearingRepository;

@Service
public class HearingServiceImpl implements HearingService {

    @Autowired
    private HearingRepository hearingRepository;

    @Autowired
    private VirtualCourtClient virtualCourtClient;

    @Autowired
    private CaseRepository caseRepository;

    private Authentication getAuth() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    private String getLoggedInEmail() {
        return getAuth().getName();
    }

    private boolean hasRole(String role) {
        return getAuth().getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_" + role));
    }

    // ===================== SCHEDULE =====================
    @Override
    public Hearing scheduleHearing(Hearing hearing) {

        if (!hasRole("CLERK")) {
            throw new AccessDeniedException("Only CLERK can schedule hearings");
        }

        Case caseData = caseRepository.findById(hearing.getCaseId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Case not found"));

        if (!caseData.getStatus().equals(CaseStatus.VERIFIED)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Case must be VERIFIED before scheduling");
        }

        // NEVER trust judge email blindly (but here clerk assigns judge)
        List<Hearing> existing = hearingRepository
                .findByJudgeEmailAndHearingDateAndHearingTime(
                        hearing.getJudgeEmail(),
                        hearing.getHearingDate(),
                        hearing.getHearingTime());

        if (!existing.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Judge already has hearing at this time");
        }

        // ✅ set hearing status first (your existing logic)
        hearing.setStatus(HearingStatus.SCHEDULED);

        // ✅ CALL VIRTUAL COURT and get JOIN URL, then store in zoomLink
        try {
            String clerkEmail = getLoggedInEmail();

            // LocalDate + LocalTime -> ISO LocalDateTime String
            String scheduledAtIso = hearing.getHearingDate().toString() + "T" + hearing.getHearingTime().toString();

            // Case title not available in your hearing model; using caseCnr
            String caseTitle = "Hearing - " + hearing.getCaseCnr();

            String joinUrl = virtualCourtClient.scheduleZoomMeeting(
                    clerkEmail,
                    hearing.getCaseCnr(),
                    caseTitle,
                    scheduledAtIso
            );

            hearing.setZoomLink(joinUrl);

        } catch (Exception ex) {
            // If virtual court fails, stop scheduling and show error clearly
            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "VirtualCourt meeting creation failed: " + ex.getMessage()
            );
        }

        // ✅ update case status (your existing logic)
        caseData.setStatus(CaseStatus.SCHEDULED);
        caseRepository.save(caseData);

        // ✅ save hearing with zoomLink
        return hearingRepository.save(hearing);
    }

    // ===================== START =====================
    @Override
    public Hearing startHearing(String hearingId) {

        if (!hasRole("JUDGE")) {
            throw new AccessDeniedException("Only JUDGE can start hearing");
        }

        Hearing hearing = hearingRepository.findById(hearingId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Hearing not found"));

        // Judge can start ONLY his own hearing
        if (!hearing.getJudgeEmail().equals(getLoggedInEmail())) {
            throw new AccessDeniedException("You are not assigned to this hearing");
        }

        if (!hearing.getStatus().equals(HearingStatus.SCHEDULED)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Hearing must be SCHEDULED to start");
        }

        hearing.setStatus(HearingStatus.STARTED);

        Case caseData = caseRepository.findById(hearing.getCaseId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Case not found"));

        caseData.setStatus(CaseStatus.HEARING_STARTED);
        caseRepository.save(caseData);

        return hearingRepository.save(hearing);
    }

    // ===================== COMPLETE =====================
    @Override
    public Hearing completeHearing(String hearingId) {

        if (!hasRole("JUDGE")) {
            throw new AccessDeniedException("Only JUDGE can complete hearing");
        }

        Hearing hearing = hearingRepository.findById(hearingId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Hearing not found"));

        if (!hearing.getJudgeEmail().equals(getLoggedInEmail())) {
            throw new AccessDeniedException("You are not assigned to this hearing");
        }

        if (!hearing.getStatus().equals(HearingStatus.STARTED)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Hearing must be STARTED before completing");
        }

        hearing.setStatus(HearingStatus.COMPLETED);

        Case caseData = caseRepository.findById(hearing.getCaseId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Case not found"));

        caseData.setStatus(CaseStatus.HEARING_COMPLETED);
        caseRepository.save(caseData);

        return hearingRepository.save(hearing);
    }

    // ===================== CALENDARS =====================

    @Override
    public List<Hearing> getJudgeCalendar(String email) {

        if (!hasRole("JUDGE")) {
            throw new AccessDeniedException("Only JUDGE can view judge calendar");
        }

        return hearingRepository.findByJudgeEmail(getLoggedInEmail());
    }

    @Override
    public List<Hearing> getLawyerCalendar(String email) {

        if (!hasRole("LAWYER")) {
            throw new AccessDeniedException("Only LAWYER can view lawyer calendar");
        }

        return hearingRepository.findByLawyerEmail(getLoggedInEmail());
    }

    @Override
    public List<Hearing> getUserHearings(String email) {

        if (!hasRole("USER")) {
            throw new AccessDeniedException("Only USER can view their hearings");
        }

        return hearingRepository.findByUserEmail(getLoggedInEmail());
    }

    @Override
    public List<Hearing> getHearingsByDate(java.time.LocalDate date) {

        if (!hasRole("CLERK")) {
            throw new AccessDeniedException("Only CLERK can view hearings by date");
        }

        return hearingRepository.findByHearingDate(date);
    }
}
