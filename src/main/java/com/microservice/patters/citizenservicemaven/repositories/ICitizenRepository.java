package com.microservice.patters.citizenservicemaven.repositories;


import com.microservice.patters.citizenservicemaven.entity.Citizen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICitizenRepository extends JpaRepository< Citizen,Integer> {

     List<Citizen> findByVaccinationCentreId(int id);
}
