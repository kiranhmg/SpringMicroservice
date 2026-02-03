package com.example.quize.dto;

import jakarta.persistence.*;



@Entity
public class QuizeData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Transient
    QuestionData questionData;


}
