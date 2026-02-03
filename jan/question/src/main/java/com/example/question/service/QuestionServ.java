package com.example.question.service;

import com.example.question.dto.QuestionData;

import java.util.List;

public interface QuestionServ {
    QuestionData save(QuestionData questionData);
    List<String> getByQid(int qid);
}
