package com.telusko.quizapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.telusko.quizapp.model.Quiz;

public interface QuizRepo extends JpaRepository<Quiz,Integer> {

}
