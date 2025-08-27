package com.qcgexercise.global_energy.repository;

import com.qcgexercise.global_energy.entity.Plant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PlantRepository extends JpaRepository<Plant, String> {

    @Query(value = """
        SELECT p.primary_fuel AS primaryFuel,
               SUM(p.capacity_mw) AS totalCapacity,
               SUM(p.capacity_mw) * 100.0 / (SELECT SUM(p2.capacity_mw) FROM plants p2) AS percentage
        FROM plants p
        GROUP BY p.primary_fuel
        ORDER BY totalCapacity DESC
        """, nativeQuery = true)
    List<GlobalFuelShare> getGlobalFuelShare();

    @Query(value = """
        SELECT p.latitude AS latitude,
               p.longitude AS longitude,
               p.name AS name,
               p.primary_fuel AS primaryFuel,
               p.capacity_mw AS capacity,
               p.country_long AS country,
               p.gppd_idnr AS key
        FROM plants p
        """, nativeQuery = true)
    List<PlantInfo> getPlantInfo();

}

