package com.qcgexercise.global_energy.service;

import com.qcgexercise.global_energy.repository.GlobalFuelShare;
import com.qcgexercise.global_energy.repository.PlantInfo;
import com.qcgexercise.global_energy.repository.PlantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlantService {

    private final PlantRepository plantRepository;

    @Autowired
    public PlantService(PlantRepository plantRepository){
        this.plantRepository = plantRepository;
    }

    public List<GlobalFuelShare> getGlobalFuelShare(){return this.plantRepository.getGlobalFuelShare();}

    public List<PlantInfo> getPlantInfo(){return this.plantRepository.getPlantInfo();}
}
