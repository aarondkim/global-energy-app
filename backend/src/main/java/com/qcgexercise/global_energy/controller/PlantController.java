package com.qcgexercise.global_energy.controller;


import com.qcgexercise.global_energy.repository.GlobalFuelShare;
import com.qcgexercise.global_energy.repository.PlantInfo;
import com.qcgexercise.global_energy.service.PlantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/plants")
public class PlantController {
    private final PlantService plantService;

    @Autowired
    public PlantController(PlantService plantService) {
        this.plantService = plantService;
    }

    @CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/fuel-share")
    public List<GlobalFuelShare> getGlobalFuelShare() {
        return plantService.getGlobalFuelShare();
    }

    @CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/map")
    public List<PlantInfo> getPlantInfo() {
        return plantService.getPlantInfo();
    }
}
