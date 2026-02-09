package com.Rajesh.Service;

import com.Rajesh.Entity.Vaccine;



public interface IVaccineService
{
    public String registerVaccineIfo(Vaccine vaccine);


    public Iterable<Vaccine> registerMultipleVaccine(Iterable<Vaccine> vaccine);
}
