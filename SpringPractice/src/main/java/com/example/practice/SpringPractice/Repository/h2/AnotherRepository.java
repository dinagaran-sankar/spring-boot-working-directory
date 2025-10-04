package com.example.practice.SpringPractice.Repository.h2;

import com.example.practice.SpringPractice.Entity.AnotherEntity;
import com.example.practice.SpringPractice.Entity.PracticeEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AnotherRepository extends CrudRepository<AnotherEntity,Integer> {

    Optional<PracticeEntity> findBydummyId(Integer dummyId);

    @Query("SELECT p.name from AnotherEntity p where dummyId=:dummyId")
    String findNameByDummyId(@Param("dummyId")Integer dummyId);
}
