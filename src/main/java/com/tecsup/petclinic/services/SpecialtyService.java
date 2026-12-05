package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.exception.SpecialtyNotFoundException;

public interface SpecialtyService {
    Specialty findById(Long id) throws SpecialtyNotFoundException;
    Specialty create(Specialty specialty);
    Specialty update(Specialty specialty);
    void delete(Long id) throws SpecialtyNotFoundException;
}