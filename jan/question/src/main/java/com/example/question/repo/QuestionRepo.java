package com.example.question.repo;

import com.example.question.dto.QuestionData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<QuestionData,Integer> {
    List<QuestionData> findByQid(Integer id);

}
