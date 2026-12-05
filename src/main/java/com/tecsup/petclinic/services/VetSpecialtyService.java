package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.VetSpecialty;
import com.tecsup.petclinic.entities.VetSpecialtyId;
import java.util.List;

public interface VetSpecialtyService {
    VetSpecialty assign(VetSpecialty vetSpecialty);
    List<VetSpecialty> findByVetId(Long vetId);
    List<VetSpecialty> findBySpecialtyId(Long specialtyId);
    void delete(VetSpecialtyId id);
}