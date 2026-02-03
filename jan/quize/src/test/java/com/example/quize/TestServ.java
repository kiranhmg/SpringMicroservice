package com.example.quize;

import com.example.quize.dto.QuizeData;
import com.example.quize.repo.QuizeRepo;
import com.example.quize.service.QuizeServe;
import com.example.quize.service.QuizeServeImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TestServ {
    @Mock
    QuizeRepo quizeRepo;
    @InjectMocks
    QuizeServeImpl quizeServe;

    @Test
    void testUnit()
    {
        List<QuizeData> mockList = List.of(new QuizeData(), new QuizeData());

        when(quizeRepo.findAll()).thenReturn(mockList);

        List<QuizeData> result = quizeServe.getQuizes();

        assertEquals(2, result.size());

        verify(quizeRepo).findAll();


    }
}
