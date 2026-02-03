package com.example.quize.service;

import com.example.quize.dto.QuestionData;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "question")
public interface FetchQuestion {
    @GetMapping("/byid")
    public List<String> byQid(@RequestParam("qid") int qid);
}
