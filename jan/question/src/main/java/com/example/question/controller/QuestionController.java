package com.example.question.controller;

import com.example.question.dto.QuestionData;
import com.example.question.service.QuestionServ;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class QuestionController {
    @Autowired
    QuestionServ questionServ;

    @PostMapping("/save")
    public QuestionData save(@RequestBody QuestionData questionData)
    {
        return questionServ.save(questionData);
    }

    @GetMapping("/byid")
    public List<String> byQid(@RequestParam int qid)
    {
        return questionServ.getByQid(qid);
    }
}
