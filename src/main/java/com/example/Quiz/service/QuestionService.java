package com.example.Quiz.service;

import com.example.Quiz.model.Question;
import com.example.Quiz.repo.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepo questionRepo;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try{
            return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK) ;
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST) ;
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try{
            return new ResponseEntity<>(questionRepo.findByCategory(category), HttpStatus.OK) ;
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST) ;
    }

    public ResponseEntity<Question> getQuestionById(Integer id) {
        try{
            Optional<Question> question = questionRepo.findById(id);
            return question.map(value -> new ResponseEntity<>(value, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(new Question(), HttpStatus.NOT_FOUND));
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return new ResponseEntity<>(new Question(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<Question> save(Question question) {
        try{
            return new ResponseEntity<>(questionRepo.save(question), HttpStatus.CREATED) ;
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return new ResponseEntity<>(new Question(), HttpStatus.BAD_REQUEST) ;
    }
}
