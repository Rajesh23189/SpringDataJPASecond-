package com.Rajesh.Service;

import com.Rajesh.Entity.Vaccine;

import java.util.Optional;


public interface IVaccineService
{
    public String registerVaccineIfo(Vaccine vaccine);


    public Iterable<Vaccine> registerMultipleVaccine(Iterable<Vaccine> vaccine);

    public Long VaccineCount();

    public Boolean checkVaccineAvailability(Integer id);

    public Iterable<Vaccine> GetAllVaccine();

    public Iterable<Vaccine> GetAllVaccineId(Iterable<Integer> id);

    public Optional<Vaccine> GetVaccineById(Integer id);



}
