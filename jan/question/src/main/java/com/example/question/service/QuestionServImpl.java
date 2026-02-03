package com.example.question.service;

import com.example.question.dto.QuestionData;
import com.example.question.repo.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;

@Service
public class QuestionServImpl implements QuestionServ{

    @Autowired
    QuestionRepo questionRepo;
    @Override
    public QuestionData save(QuestionData questionData) {
        return questionRepo.save(questionData);
    }

    @Override
    public List<String> getByQid(int qid) {
       List<QuestionData> data=questionRepo.findByQid(qid);
       List<String> list=new LinkedList<>();
       for (QuestionData d:data)
       {
           list.add(d.getQuestion());
       }
         return list;
}
}