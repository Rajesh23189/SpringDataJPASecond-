package com.Rajesh.Service;

import com.Rajesh.Entity.Vaccine;
import com.Rajesh.Repo.IVaccineRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.classfile.Opcode;
import java.util.Optional;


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

    @Override
    public Long VaccineCount()
    {
        return repo.count();
    }

    @Override
    public Boolean checkVaccineAvailability(Integer id)
    {
        return repo.existsById(id);
    }


    @Override
    public Iterable<Vaccine> GetAllVaccine()
    {
        return repo.findAll();
    }

    @Override
    public Iterable<Vaccine> GetAllVaccineId(Iterable<Integer> id)
    {

        return repo.findAllById(id);
    }

    @Override
    public Optional<Vaccine> GetVaccineById(Integer id)
    {
        return repo.findById(id);
    }

    @Override
    public String toString() {
        return "VaccineService{" +
                "repo=" + repo +
                '}';
    }
}
