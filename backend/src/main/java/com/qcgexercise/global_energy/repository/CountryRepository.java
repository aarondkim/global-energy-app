package com.qcgexercise.global_energy.repository;

import com.qcgexercise.global_energy.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CountryRepository extends JpaRepository<Country, String> {

    @Query(value = "SELECT * FROM countries ORDER BY capacity DESC LIMIT 25", nativeQuery = true)
    List<Country> findTop25ByCapacity();

    @Query("SELECT c FROM Country c ORDER BY c.countryLong")
    List<Country> findAllSorted();

    @Query("SELECT c FROM Country c WHERE c.countryLong = :cName")
    Optional<Country> findByCountryLong(String cName);

}
