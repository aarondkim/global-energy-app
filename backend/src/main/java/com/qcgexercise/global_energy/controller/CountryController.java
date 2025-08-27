package com.qcgexercise.global_energy.controller;

import com.qcgexercise.global_energy.entity.Country;
import com.qcgexercise.global_energy.service.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "api/countries")
public class CountryController {

    private final CountryService countryService;

    @Autowired
    public CountryController(CountryService countryService){
        this.countryService = countryService;
    }

    @CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/all")
    public List<Country> getAll() {return this.countryService.getAllSorted();}

    @CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/top25")
    public List<Country> getTop25ByCapacity(){
        return countryService.getTop25ByCapacity();
    }

    @CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/{cName}")
    public Optional<Country> getCountryByName(@PathVariable String cName){
        return countryService.getCountryByName(cName);
    }

    @CrossOrigin(origins = "http://localhost:5173")
    @PutMapping("/{cName}/capacity/{newCapacity}")
    public Optional<Country> updateCapacity(@PathVariable String cName, @PathVariable Double newCapacity){
        return countryService.updateCapacity(cName, newCapacity);
    }

    @CrossOrigin(origins = "http://localhost:5173")
    @PutMapping("/{cName}/generation/{year}/{newGen}")
    public Optional<Country> updateGeneration(@PathVariable String cName, @PathVariable int year, @PathVariable Double newGen){
        return countryService.updateGeneration(cName, newGen, year);
    }
}

