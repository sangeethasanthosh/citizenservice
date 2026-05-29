package com.microservice.patters.citizenservicemaven.service;


import com.microservice.patters.citizenservicemaven.entity.Citizen;
import com.microservice.patters.citizenservicemaven.repositories.ICitizenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CitizenService {

    @Autowired
    ICitizenRepository iCitizenRepository;

    public List<Citizen> getCitizen(Integer id){

        return iCitizenRepository.findByVaccinationCentreId(id);
    }

    public void save(Citizen citizen){
         iCitizenRepository.save(citizen);
    }

    public Optional<Citizen> getCitizenBy(Integer id) {
        return iCitizenRepository.findById(id);
    }
}
