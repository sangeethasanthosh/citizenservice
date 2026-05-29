package com.microservice.patters.citizenservicemaven.controllers;

import com.microservice.patters.citizenservicemaven.entity.Citizen;
import com.microservice.patters.citizenservicemaven.service.CitizenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/citizen")
public class CitizenController {

    @Autowired
    CitizenService citizenService;



    @PostMapping("/save")
    public ResponseEntity<String> saveCitizen(@RequestBody Citizen citizen){
        citizenService.save(citizen);
         return new ResponseEntity<>("Saved Citizen to Repo", HttpStatus.OK);
    }

    @GetMapping("/citizenId/{id}")
    public ResponseEntity<Citizen> getCitizenById(@PathVariable Integer id){
        Optional<Citizen> citizen=citizenService.getCitizenBy(id);
        if(citizen.isPresent()){
            return new ResponseEntity<>(citizen.get(), HttpStatus.OK);
        }
        else
            return new ResponseEntity<>(null, HttpStatus.OK);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<List<Citizen>> getCitizenByVaccinationCentreId(@PathVariable Integer id){
        List<Citizen> citizen=citizenService.getCitizen(id);
        return new ResponseEntity<>(citizen, HttpStatus.OK);
    }
}
