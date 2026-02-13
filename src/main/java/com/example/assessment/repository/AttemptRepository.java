package com.example.assessment.repository;

import com.example.assessment.entity.Attempt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttemptRepository extends JpaRepository<Attempt, Long> {
    List<Attempt> findByAssessmentIdOrderByScoreDesc(Long assessmentId);
}
