package com.example.practice.SpringPractice.Services;

import com.example.practice.SpringPractice.DTO.PracticeDTO;
import com.example.practice.SpringPractice.Entity.AnotherEntity;
import com.example.practice.SpringPractice.Entity.PracticeEntity;
import com.example.practice.SpringPractice.Repository.h2.AnotherRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AnotherServicesImpl implements AnotherServices{

    private AnotherRepository anotherRepository ;

    @Override
    public boolean createNewServices(PracticeDTO practiceDTO) {

        AnotherEntity practice = new AnotherEntity();
        practice.setName(practiceDTO.getName());
        practice.setAddress(practiceDTO.getAddress());
        System.out.println("entity stored value : " + practice.getName()
                + " " + practice.getAddress());
        anotherRepository.save(practice);
        return true;
    }

    @Override
    public PracticeDTO findNewServices(Integer dummyId) {


        AnotherEntity byId = anotherRepository.findById(dummyId)
                .orElseGet(()->new AnotherEntity(1,"name","address"));
        System.out.println("get mappig services : " + byId.getName());
        PracticeDTO practiceDTO = new PracticeDTO();
        practiceDTO.setName(byId.getName());
        practiceDTO.setAddress(byId.getAddress());

        return practiceDTO;
    }

    @Override
    public String getNameById(Integer dummyId) {
        String nameByDummyId = anotherRepository.findNameByDummyId(dummyId);
        return nameByDummyId;
    }


}
