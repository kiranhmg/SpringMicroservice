package com.example.quize.controller;

import com.example.quize.dto.QuestionData;
import com.example.quize.dto.QuizeData;
import com.example.quize.service.FetchQuestion;
import com.example.quize.service.QuizeServe;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class QuizeController {
    @Autowired
    QuizeServe quizeServe;

    @Autowired
    FetchQuestion fetchQuestion;

    @PostMapping("/save")
    public QuizeData save(@RequestBody QuizeData quizeData)
    {
      return   quizeServe.save(quizeData);
    }

    @GetMapping("/get")
    public List<QuizeData> getAll()
    {
        return quizeServe.getQuizes();
    }

    @GetMapping("/questions")
    public List<String> getQuestions(@RequestParam int id) {
        return fetchQuestion.byQid(id);
    }

    @GetMapping("/qbyid/{id}")
    public QuizeData findById(@PathVariable int id)
    {

      return quizeServe.getById(id);
    }
}
