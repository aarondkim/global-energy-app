package com.qcgexercise.global_energy.service;

import com.qcgexercise.global_energy.entity.Country;
import com.qcgexercise.global_energy.repository.CountryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;

@Service
public class CountryService {

    private final CountryRepository countryRepository;

    @Autowired
    public CountryService(CountryRepository countryRepository){
        this.countryRepository = countryRepository;
    }

    public List<Country> getAll() {return countryRepository.findAll();}

    public List<Country> getAllSorted() {return countryRepository.findAllSorted();}

    public List<Country> getTop25ByCapacity() {
        return countryRepository.findTop25ByCapacity();
    }

    public Optional<Country> getCountryByName(String cName) {
        return countryRepository.findByCountryLong(cName);
    }

    @Transactional
    public Optional<Country> updateCapacity(String cName, Double newCapacity) {
        Optional<Country> optionalCountry = countryRepository.findByCountryLong(cName);
        if (optionalCountry.isPresent()) {
            Country country = optionalCountry.get();
            country.setCapacity(newCapacity);
            countryRepository.save(country);
            return Optional.of(country);
        }
        return Optional.empty();
    }

    @Transactional
    public Optional<Country> updateGeneration(String cName, Double newGen, int year) {
        Optional<Country> optionalCountry = countryRepository.findByCountryLong(cName);
        if (optionalCountry.isPresent()) {
            Country country = optionalCountry.get();

            switch (year) {
                case 2013 -> country.setGeneration2013(newGen);
                case 2014 -> country.setGeneration2014(newGen);
                case 2015 -> country.setGeneration2015(newGen);
                case 2016 -> country.setGeneration2016(newGen);
                case 2017 -> country.setGeneration2017(newGen);
                case 2018 -> country.setGeneration2018(newGen);
                case 2019 -> country.setGeneration2019(newGen);
                default -> throw new IllegalArgumentException("Unsupported year: " + year);
            }

            countryRepository.save(country);
            return Optional.of(country);
        }
        return Optional.empty();
    }
}

