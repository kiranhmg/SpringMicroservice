package com.example.quize.service;

import com.example.quize.dto.QuizeData;
import com.example.quize.exceptions.QuestionNotFoundException;
import com.example.quize.repo.QuizeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizeServeImpl implements QuizeServe{
    @Autowired
    QuizeRepo quizeRepo;

    @Override
    public QuizeData save(QuizeData quizeData) {
        return quizeRepo.save(quizeData);
    }

    @Override
    public List<QuizeData> getQuizes() {
        return quizeRepo.findAll();
    }

    @Override
    public QuizeData getById(int id) {
        QuizeData data=quizeRepo.findById(id).get();
        if(data==null)
        {
            throw new QuestionNotFoundException("quize with this with this id is not found");
        }
        return data;
    }
}
