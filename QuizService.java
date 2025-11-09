package com.telusko.quizapp.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.telusko.quizapp.Entity.Question;
import com.telusko.quizapp.Entity.QuestionWrapper;
import com.telusko.quizapp.Entity.Quiz;
import com.telusko.quizapp.Entity.Response;
import com.telusko.quizapp.QuestionDao.QuestionDao;
import com.telusko.quizapp.QuestionDao.QuizDao;

@Service
public class QuizService {
	
	@Autowired
	QuizDao quizDao;
	
	@Autowired
	QuestionDao questionDao;

	
	//here we have generated a random questions with title and now we are saving it
	public ResponseEntity<String> createQuiz(String category, int noOfQuestions, String title) {
		List<Question> questions = questionDao.findRandomQuestionsByCategory(category, noOfQuestions);  //here we can't use findAll() because we required to fetch random questions not all so therefore we created our own method
		
		// limit the list manually in Java
	    List<Question> limitedQuestions = questions.stream()
	        .limit(noOfQuestions)
	        .toList();
	    
		Quiz quiz= new Quiz();
		quiz.setTitle(title);
		quiz.setQuestions(questions);
		quizDao.save(quiz);
		
		return new ResponseEntity<>("success",HttpStatus.CREATED);
	}


	public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
		Optional<Quiz> quiz = quizDao.findById(id);   //optional<Quiz> means the data might come or not therefore we use optional 
		List<Question> quesFromDb = quiz.get().getQuestions();
		List<QuestionWrapper> quesForUser = new ArrayList<>();
		
		for(Question q: quesFromDb) {
			QuestionWrapper qw = new QuestionWrapper(q.getId(),
					q.getQuesTitle(),
					q.getOpt1(),
					q.getOpt2(),
					q.getOpt3(),
					q.getOpt4());
		
			quesForUser.add(qw);
		}
		
		return new ResponseEntity<>(quesForUser, HttpStatus.OK);
	}


	public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
		//here we use .get() therefore we do not use optional
		Quiz quiz = quizDao.findById(id).get(); //here we take quiz object because in one quiz have multiple options
		List<Question> questions = quiz.getQuestions();
		int right = 0;
		int i = 0;
		for(Response response : responses) {
			if(response.getResponse().equals(questions.get(i).getCorrectAns()))
				right++;
			i++;
		}
		
		return new ResponseEntity<>(right, HttpStatus.OK);
	}

}
