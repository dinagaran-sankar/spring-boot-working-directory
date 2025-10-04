package com.example.practice.SpringPractice.Repository;

import com.example.practice.SpringPractice.DTO.PracticeDTO;
import com.example.practice.SpringPractice.Entity.PracticeEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class PracticeFoundRepositoryImpl implements PracticeFoundRepository{

    private EntityManager entityManager;

    @Override
    public PracticeDTO findNameById(Integer dummyId) {

        String jpql = "SELECT p.name from PracticeEntity p where dummyId=:dummyId";
        TypedQuery<String> query = entityManager.createQuery(jpql, String.class);
        query.setParameter("dummyId",dummyId);
        String singleResult = query.getSingleResult();
        PracticeDTO practiceDTO = new PracticeDTO();
        practiceDTO.setName(singleResult);
        return practiceDTO;
    }

}
