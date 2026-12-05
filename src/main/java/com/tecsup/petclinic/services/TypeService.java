package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Type;
import com.tecsup.petclinic.exception.TypeNotFoundException;

public interface TypeService {
    Type findById(Long id) throws TypeNotFoundException;
    Type create(Type type);
    Type update(Type type);
    void delete(Long id) throws TypeNotFoundException;
}