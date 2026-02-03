package com.example.quize.service;

import com.example.quize.dto.QuizeData;

import java.util.List;

public interface QuizeServe {
    QuizeData save(QuizeData quizeData);
    List<QuizeData> getQuizes();
    QuizeData getById(int id);
}
