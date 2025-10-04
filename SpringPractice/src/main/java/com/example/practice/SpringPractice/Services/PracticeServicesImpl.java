package com.example.practice.SpringPractice.Services;

import com.example.practice.SpringPractice.DTO.PracticeDTO;
import com.example.practice.SpringPractice.Entity.PracticeEntity;
import com.example.practice.SpringPractice.Repository.mysql.PracticeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PracticeServicesImpl implements PracticeServices{

    private PracticeRepository practiceRepository;

    @Override
    public boolean createNewServices(PracticeDTO practiceDTO) {

        PracticeEntity practice = new PracticeEntity();
        practice.setName(practiceDTO.getName());
        practice.setAddress(practiceDTO.getAddress());
        System.out.println("entity stored value : " + practice.getName()
                + " " + practice.getAddress());
        practiceRepository.save(practice);
        return true;
    }

    @Override
    public PracticeDTO findNewServices(Integer dummyId) {


        PracticeEntity byId = practiceRepository.findById(dummyId)
                .orElseGet(()->new PracticeEntity(1,"name","address"));
        System.out.println("get mappig services : " + byId.getName());
        PracticeDTO practiceDTO = new PracticeDTO();
        practiceDTO.setName(byId.getName());
        practiceDTO.setAddress(byId.getAddress());

        return practiceDTO;
    }

    @Override
    public String getNameById(Integer dummyId) {
        String nameByDummyId = practiceRepository.findNameByDummyId(dummyId);
        return nameByDummyId;
    }


}
