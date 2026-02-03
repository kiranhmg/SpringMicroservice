package com.example.quize.repo;

import com.example.quize.dto.QuizeData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizeRepo extends JpaRepository<QuizeData,Integer> {
}
