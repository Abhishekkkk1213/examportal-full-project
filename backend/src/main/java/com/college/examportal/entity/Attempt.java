package com.college.examportal.entity;

import jakarta.persistence.*;

@Entity
public class Attempt {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userName;
    private Long quizId;
    private Integer totalQuestions;
    private Integer correct;
    private Integer score;

    // getters & setters
}
