package com.kce.casemangamentservices.hearing.controller;
import java.time.LocalDate;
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

import com.kce.casemangamentservices.hearing.model.Hearing;
import com.kce.casemangamentservices.hearing.service.HearingService;
@RestController
@RequestMapping("/api/hearings")
@CrossOrigin
public class HearingController {

    @Autowired
    private HearingService hearingService;

    // Clerk schedules
    @PostMapping("/schedule")
    public Hearing schedule(@RequestBody Hearing hearing) {
        return hearingService.scheduleHearing(hearing);
    }

    // Judge starts
    @PutMapping("/start/{hearingId}")
    public Hearing start(@PathVariable String hearingId) {
        return hearingService.startHearing(hearingId);
    }

    // Judge completes
    @PutMapping("/complete/{hearingId}")
    public Hearing complete(@PathVariable String hearingId) {
        return hearingService.completeHearing(hearingId);
    }

    // Judge calendar
    @GetMapping("/judge/{email}")
    public List<Hearing> judgeCalendar(@PathVariable String email) {
        return hearingService.getJudgeCalendar(email);
    }

    // Lawyer calendar
    @GetMapping("/lawyer/{email}")
    public List<Hearing> lawyerCalendar(@PathVariable String email) {
        return hearingService.getLawyerCalendar(email);
    }

    // User upcoming hearings
    @GetMapping("/user/{email}")
    public List<Hearing> userHearings(@PathVariable String email) {
        return hearingService.getUserHearings(email);
    }

    // Filter by date
    @GetMapping("/date/{date}")
    public List<Hearing> getByDate(@PathVariable String date) {
        return hearingService.getHearingsByDate(LocalDate.parse(date));
    }

}
