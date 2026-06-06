package com.example.speciwise.repository;

import com.example.speciwise.model.QuizResponse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizRepository extends JpaRepository<QuizResponse, Long> {
    QuizResponse findTopByOrderByIdDesc();
}