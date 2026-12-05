package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.VetSpecialty;
import com.tecsup.petclinic.entities.VetSpecialtyId;
import com.tecsup.petclinic.repositories.VetSpecialtyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VetSpecialtyServiceImpl implements VetSpecialtyService {

    private final VetSpecialtyRepository repository;

    @Override
    public VetSpecialty assign(VetSpecialty vetSpecialty) {
        return repository.save(vetSpecialty);
    }

    @Override
    public List<VetSpecialty> findByVetId(Long vetId) {
        return repository.findByIdVetId(vetId);
    }

    @Override
    public List<VetSpecialty> findBySpecialtyId(Long specialtyId) {
        return repository.findByIdSpecialtyId(specialtyId);
    }

    @Override
    public void delete(VetSpecialtyId id) {
        repository.deleteById(id);
    }
}