package com.Rajesh.Repo;

import com.Rajesh.Entity.Vaccine;
import org.springframework.data.repository.CrudRepository;

public interface IVaccineRepo extends CrudRepository<Vaccine , Integer> {
}
