package com.telusko.quizapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.telusko.quizapp.model.Question;
import com.telusko.quizapp.model.QuestionWrapper;
import com.telusko.quizapp.model.Quiz;
import com.telusko.quizapp.model.Response;
import com.telusko.quizapp.repository.QuestionRepo;
import com.telusko.quizapp.repository.QuizRepo;

@Service
public class QuizService {
	
	@Autowired
	QuizRepo quizRepo;
	
	@Autowired
	QuestionRepo questionRepo;
	
	public ResponseEntity<String> createQuiz(String category,int numQ,String title)
	{
		List<Question> questions=questionRepo.findRandomQuestionsByCategory(category,numQ);
		Quiz quiz=new Quiz();
		quiz.setTitle(title);
		quiz.setQuestions(questions);
		
		quizRepo.save(quiz);
		
	
		return new ResponseEntity<>("SUCCESS",HttpStatus.CREATED);
	}
	
	public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(int id)
	{
		Optional<Quiz> quiz=quizRepo.findById(id);
		List<Question> questionFromDB=quiz.get().getQuestions();
		List<QuestionWrapper> questionsForUser=new ArrayList<>();
		
		for(Question q: questionFromDB)
		{
			QuestionWrapper qw=new QuestionWrapper(q.getId(),q.getQuestion_title(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
			questionsForUser.add(qw);
			
		}
	
		
		return new ResponseEntity(questionsForUser,HttpStatus.OK);
	}
	
	public ResponseEntity<Integer> submitQuiz(int id, List<Response> responses)
	{
		
		Quiz quiz=quizRepo.findById(id).get();
		List<Question> questions=quiz.getQuestions();
		int mark=0;
		int i=0;
		for(Response res:responses)
		{
			if(res.getResponse().equals(questions.get(i).getRight_answer()))
			{
				mark++;
			}
			i++;
			
		}
		return new ResponseEntity<>(mark,HttpStatus.OK);
	}

}
