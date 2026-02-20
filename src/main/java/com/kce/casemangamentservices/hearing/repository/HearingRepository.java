package com.kce.casemangamentservices.hearing.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.kce.casemangamentservices.hearing.model.Hearing;

@Repository
public interface HearingRepository extends MongoRepository<Hearing, String> {

    List<Hearing> findByJudgeEmail(String judgeEmail);

    List<Hearing> findByLawyerEmail(String lawyerEmail);

    List<Hearing> findByUserEmail(String userEmail);

    List<Hearing> findByHearingDate(LocalDate hearingDate);

    List<Hearing> findByJudgeEmailAndHearingDateAndHearingTime(
            String judgeEmail,
            LocalDate hearingDate,
            LocalTime hearingTime
    );
}
