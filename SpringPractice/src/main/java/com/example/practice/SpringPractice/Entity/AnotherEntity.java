package com.example.practice.SpringPractice.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "victim")
public class AnotherEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dummyId")
    private Integer dummyId;
    @Column(name = "dummyName",nullable = false)
    private String name;
    @Column(name = "dummyAddress",nullable = false)
    private String address;
}
