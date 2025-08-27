package com.qcgexercise.global_energy.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "plants")
@Getter
@Setter
@NoArgsConstructor
public class Plant {

    private String country;

    @Column(name = "country_long")
    private String countryLong;

    private String name;

    @Id
    @Column(name = "gppd_idnr")
    private String gppdIdnr;

    @Column (name = "capacity_mw")
    private Double capacity;

    private Double latitude;

    private Double longitude;

    @Column (name = "primary_fuel")
    private String primaryFuel;

    @Column (name = "other_fuel1")
    private String otherFuel1;

    @Column (name = "other_fuel2")
    private String otherFuel2;

    @Column (name = "other_fuel3")
    private String otherFuel3;

    @Column (name = "commissioning_year")
    private Double commissioningYear;

    private String owner;

    private String source;

    private String url;

    @Column (name = "geolocation_source")
    private String geolocationSource;

    @Column (name = "wepp_id")
    private String weppId;

    @Column (name = "year_of_capacity_data")
    private Integer yearOfCapacityData;

    @Column(name = "generation_gwh_2013")
    private Double generation2013;

    @Column(name = "generation_gwh_2014")
    private Double generation2014;

    @Column(name = "generation_gwh_2015")
    private Double generation2015;

    @Column(name = "generation_gwh_2016")
    private Double generation2016;

    @Column(name = "generation_gwh_2017")
    private Double generation2017;

    @Column(name = "generation_gwh_2018")
    private Double generation2018;

    @Column(name = "generation_gwh_2019")
    private Double generation2019;

    @Column(name = "generation_data_source")
    private String generationDataSource;

    @Column(name = "estimated_generation_gwh_2013")
    private Double estGeneration2013;

    @Column(name = "estimated_generation_gwh_2014")
    private Double estGeneration2014;

    @Column(name = "estimated_generation_gwh_2015")
    private Double estGeneration2015;

    @Column(name = "estimated_generation_gwh_2016")
    private Double estGeneration2016;

    @Column(name = "estimated_generation_gwh_2017")
    private Double estGeneration2017;

    @Column(name = "estimated_generation_note_2013")
    private String estGeneration2013Note;

    @Column(name = "estimated_generation_note_2014")
    private String estGeneration2014Note;

    @Column(name = "estimated_generation_note_2015")
    private String estGeneration2015Note;

    @Column(name = "estimated_generation_note_2016")
    private String estGeneration2016Note;

    @Column(name = "estimated_generation_note_2017")
    private String estGeneration2017Note;

}
