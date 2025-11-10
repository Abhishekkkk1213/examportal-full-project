package com.college.examportal.controller;

import com.college.examportal.entity.Quiz;
import com.college.examportal.repo.QuizRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    private final QuizRepository repo;

    public QuizController(QuizRepository repo){
        this.repo = repo;
    }

    @PostMapping
    public Quiz create(@RequestBody Quiz quiz){
        return repo.save(quiz);
    }

    @GetMapping
    public List<Quiz> all(){
        return repo.findAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        repo.deleteById(id);
    }
}
