package com.telusko.quizapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.telusko.quizapp.model.Question;
import com.telusko.quizapp.repository.QuestionRepo;

@Service
public class QuestionService {
	
	
	@Autowired
	private QuestionRepo repo;
	
	public ResponseEntity<List<Question>> getAllQuestion()
	{
		try
		{
			return new ResponseEntity<>(repo.findAll(),HttpStatus.OK);
		}
		catch(Exception e){
			{
				e.printStackTrace();
			}
		}
		return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
	}
	
	public ResponseEntity<List<Question>> getByCategory(String category){
		
		try
		{
			return new ResponseEntity<>(repo.findByCategory(category),HttpStatus.OK);
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
	}
	
	public ResponseEntity<String> addQuestion(Question question)
	{
		repo.save(question);
		return new ResponseEntity<>("SUCCESS",HttpStatus.CREATED);
	}
	

}
