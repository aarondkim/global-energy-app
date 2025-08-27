package com.qcgexercise.global_energy.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "countries")
@Getter
@Setter
@NoArgsConstructor
public class Country {

    @Id
    private String country;

    @Column(name = "country_long")
    private String countryLong;

    @Column(name = "generation_2013")
    private Double generation2013;

    @Column(name = "generation_2014")
    private Double generation2014;

    @Column(name = "generation_2015")
    private Double generation2015;

    @Column(name = "generation_2016")
    private Double generation2016;

    @Column(name = "generation_2017")
    private Double generation2017;

    @Column(name = "generation_2018")
    private Double generation2018;

    @Column(name = "generation_2019")
    private Double generation2019;

    @Column(name = "est_generation_2013")
    private Double estGeneration2013;

    @Column(name = "est_generation_2014")
    private Double estGeneration2014;

    @Column(name = "est_generation_2015")
    private Double estGeneration2015;

    @Column(name = "est_generation_2016")
    private Double estGeneration2016;

    @Column(name = "est_generation_2017")
    private Double estGeneration2017;

    private Double capacity;

    public void setCapacity(Double capacity) {
        this.capacity = capacity;
    }

    public void setGeneration2013(Double newGen){
        this.generation2013 = newGen;
    }

    public void setGeneration2014(Double newGen){
        this.generation2014 = newGen;
    }

    public void setGeneration2015(Double newGen){
        this.generation2015 = newGen;
    }

    public void setGeneration2016(Double newGen){
        this.generation2016 = newGen;
    }

    public void setGeneration2017(Double newGen){
        this.generation2017 = newGen;
    }

    public void setGeneration2018(Double newGen){
        this.generation2018 = newGen;
    }

    public void setGeneration2019(Double newGen){
        this.generation2019 = newGen;
    }

}
