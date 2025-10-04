package com.example.practice.SpringPractice.Controller;

import com.example.practice.SpringPractice.DTO.PracticeDTO;
import com.example.practice.SpringPractice.Services.AnotherServicesImpl;
import com.example.practice.SpringPractice.Services.PracticeServicesImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/apiDatabase")
@AllArgsConstructor
public class AnotherController {

    private AnotherServicesImpl anotherServices;

//    public PracticeController(PracticeServicesImpl practiceServices) {
//        this.practiceServices = practiceServices;
//    }


    @PostMapping("/h2")
    public ResponseEntity<String> getPractice(@RequestBody PracticeDTO practiceDTO)
    {
        boolean newServices = anotherServices.createNewServices(practiceDTO);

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
        PracticeDTO newServices = anotherServices.findNewServices(dummyId);
        return ResponseEntity.status(HttpStatus.OK).body(newServices);
    }

    @GetMapping(value = "/{dummyId}",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getName(@PathVariable Integer dummyId)
    {
        String nameById = anotherServices.getNameById(dummyId);

        return ResponseEntity.ok().body(nameById);
    }




}
