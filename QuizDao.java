package com.telusko.quizapp.QuestionDao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.telusko.quizapp.Entity.Quiz;

public interface QuizDao extends JpaRepository<Quiz, Integer>{

}
