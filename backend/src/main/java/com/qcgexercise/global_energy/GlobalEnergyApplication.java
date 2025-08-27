package com.qcgexercise.global_energy;

import com.qcgexercise.global_energy.repository.CountryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GlobalEnergyApplication {

	public static void main(String[] args) {
		SpringApplication.run(GlobalEnergyApplication.class, args);
	}

}
