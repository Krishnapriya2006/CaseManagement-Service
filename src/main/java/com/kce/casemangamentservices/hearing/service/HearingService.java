package com.kce.casemangamentservices.hearing.service;

import java.time.LocalDate;
import java.util.List;

import com.kce.casemangamentservices.hearing.model.Hearing;

public interface HearingService {
      Hearing scheduleHearing(Hearing hearing);

    Hearing startHearing(String hearingId);

    Hearing completeHearing(String hearingId);

    List<Hearing> getJudgeCalendar(String email);

    List<Hearing> getLawyerCalendar(String email);

    List<Hearing> getUserHearings(String email);

    List<Hearing> getHearingsByDate(LocalDate date);
}
