package com.example.practice.SpringPractice.Services;

import com.example.practice.SpringPractice.DTO.PracticeDTO;

public interface PracticeServices {

    boolean createNewServices(PracticeDTO practiceDTO);

    PracticeDTO findNewServices(Integer dummyId);

    String getNameById(Integer dummyId);
}
