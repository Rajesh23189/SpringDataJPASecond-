package com.Rajesh.Service;

import com.Rajesh.Entity.Vaccine;
import com.Rajesh.Repo.IVaccineRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class VaccineService implements IVaccineService{

    private IVaccineRepo repo;

    @Autowired
    public void setRepo(IVaccineRepo repo)
    {
        this.repo = repo;
    }


    @Override
    public String registerVaccineIfo(Vaccine vaccine)
    {
         Vaccine vacc = repo.save(vaccine);

         return "Vaccine Info Registered With id "+vacc.getId();

    }

    @Override
    public Iterable<Vaccine> registerMultipleVaccine(Iterable<Vaccine> vacc)
    {
         return repo.saveAll(vacc);
    }

}
