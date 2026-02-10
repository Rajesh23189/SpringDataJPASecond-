package com.Rajesh;

import com.Rajesh.Entity.Vaccine;
import com.Rajesh.Service.VaccineService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@SpringBootApplication
public class SpringDataJpaSecendApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext container = SpringApplication.
				                                  run(SpringDataJpaSecendApplication.class, args);

//		VaccineService vaccineService  = container.getBean(VaccineService.class);
//
//		String status = vaccineService.registerVaccineIfo(new Vaccine("covid19","Microsoft",23.012));
//		System.out.println(status);




//		List<Vaccine> vaccines = new ArrayList<>();
//		vaccines.add(new Vaccine("Polio","WHO",5563.2));
//		vaccines.add(new Vaccine("CovidShiels","Astrazenica",23433.2));
//		vaccines.add( new Vaccine("Covaxin","BharatBio",56333.2));
//
//		VaccineService vaccineService  = container.getBean(VaccineService.class);
//
//		vaccineService.registerMultipleVaccine(vaccines).forEach(v-> System.out.println(v));





		 /** Give Vaccine Availability And Total Count **/

//		VaccineService vaccineService = container.getBean(VaccineService.class);
//        	Long count = vaccineService.VaccineCount();
//		System.out.println("Total Vaccine Available : "+count);
//		System.out.println("This Id Vaccine Available : "+vaccineService.checkVaccineAvailability(52));



		/** Find All Vaccine **/
//		VaccineService vaccineService = container.getBean(VaccineService.class);
//		 vaccineService.GetAllVaccine().forEach(vaccine-> System.out.println(vaccine));

		/** Find All Vaccine With Id **/

//		List<Integer> id_list = new ArrayList<>();
//		id_list.add(52);
//		id_list.add(53);
//		id_list.add(54);
//		VaccineService vaccineService = container.getBean(VaccineService.class);
//		vaccineService.GetAllVaccineId(id_list).forEach(vaccine -> System.out.println(vaccine));


		/** Find Vaccine With Id **/

		VaccineService vaccineService = container.getBean(VaccineService.class);

		int id = 52;
		Optional<Vaccine> optional =  vaccineService.GetVaccineById(52);

		if(optional.isPresent())
		{
			System.out.println(optional.get());
		}
		else
		{
			System.out.println("Vaccine With "+id+" Not Present In The Record");
		}

	}

}
