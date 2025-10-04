package com.example.practice.SpringPractice.DTO;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Data
public class PracticeDTO {

    private String name;
    private String address;
}
