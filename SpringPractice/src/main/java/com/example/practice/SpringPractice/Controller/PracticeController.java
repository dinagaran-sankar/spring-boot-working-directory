package com.example.practice.SpringPractice.Controller;

import com.example.practice.SpringPractice.DTO.PracticeDTO;
import com.example.practice.SpringPractice.Entity.PracticeEntity;
import com.example.practice.SpringPractice.Services.PracticeServicesImpl;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/apiPractice")
@AllArgsConstructor
public class PracticeController {

    private PracticeServicesImpl practiceServices;

//    public PracticeController(PracticeServicesImpl practiceServices) {
//        this.practiceServices = practiceServices;
//    }


    @PostMapping("/api")
    public ResponseEntity<String> getPractice(@RequestBody PracticeDTO practiceDTO)
    {
        boolean newServices = practiceServices.createNewServices(practiceDTO);

        if (newServices) {
            return ResponseEntity.status(HttpStatus.OK).body("insert happened successfully");
        }
        else {
            return ResponseEntity.status(HttpStatus.CREATED).body("insert failed");
        }
    }

    @GetMapping(value = "/dummyId",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PracticeDTO> getById(@RequestParam Integer dummyId)
    {
        System.out.println("get mappig: " + dummyId);
        PracticeDTO newServices = practiceServices.findNewServices(dummyId);
        return ResponseEntity.status(HttpStatus.OK).body(newServices);
    }

    @GetMapping(value = "/{dummyId}",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getName(@PathVariable Integer dummyId)
    {
        String nameById = practiceServices.getNameById(dummyId);

        return ResponseEntity.ok().body(nameById);
    }


}
