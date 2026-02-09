package com.Rajesh;

import com.Rajesh.Entity.Vaccine;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.ArrayList;
import java.util.List;


@SpringBootApplication
public class SpringDataJpaSecendApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext container = SpringApplication.
				                                  run(SpringDataJpaSecendApplication.class, args);

//		VaccineService vaccineService  = container.getBean(VaccineService.class);
//
//		String status = vaccineService.registerVaccineIfo(new Vaccine("covid19","Microsoft",23.012));
//		System.out.println(status);

		Vaccine vaccine1 = new Vaccine("Polio","WHO",5563.2);
		Vaccine vaccine2 = new Vaccine("CovidShiels","Astrazenica",23433.2);
		Vaccine vaccine3 = new Vaccine("Covaxin","BharatBio",56333.2);

		List<Vaccine> vaccines = new ArrayList<>();
		vaccines.add(vaccine1);

		List<Vaccine> vaccines2 = new ArrayList<>();


	}

}
