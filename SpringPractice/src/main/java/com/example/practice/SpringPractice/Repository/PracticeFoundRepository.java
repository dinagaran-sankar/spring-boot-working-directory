package com.example.practice.SpringPractice.Repository;

import com.example.practice.SpringPractice.DTO.PracticeDTO;

public interface PracticeFoundRepository {

    PracticeDTO findNameById(Integer dummyId);
}
