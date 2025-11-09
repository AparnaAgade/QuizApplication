package com.telusko.quizapp.QuestionDao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.telusko.quizapp.Entity.Question;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {

	List<Question> findByCategory(String category);
	
	@Query(
		    value = "SELECT * FROM question WHERE category = :category ORDER BY RAND()",
		    nativeQuery = true)
		List<Question> findRandomQuestionsByCategory(@Param("category") String category, int noOfQuestions);

	
//	@Query(
//			value = "SELECT * FROM question q WHERE q.category=:category ORDER BY RAND() LIMIT ?1",
//			nativeQuery = true)   //here 1st u'r going to add your query and 2nd one is the native query
//	
//	List<Question> findRandomQuestionsByCategory(@Param("category") String category,
//			@Param("noOfQuestions") int noOfQuestions);
}
