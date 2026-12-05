package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.exception.SpecialtyNotFoundException;
import com.tecsup.petclinic.repositories.SpecialtyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SpecialtyServiceImpl implements SpecialtyService {

    private final SpecialtyRepository repository;

    @Override
    public Specialty findById(Long id) throws SpecialtyNotFoundException {
        return repository.findById(id).orElseThrow(() -> new SpecialtyNotFoundException("No encontrada"));
    }

    @Override
    public Specialty create(Specialty specialty) {
        return repository.save(specialty);
    }

    @Override
    public Specialty update(Specialty specialty) {
        return repository.save(specialty);
    }

    @Override
    public void delete(Long id) throws SpecialtyNotFoundException {
        repository.delete(findById(id));
    }
}