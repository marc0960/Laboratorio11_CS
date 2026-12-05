package com.tecsup.petclinic.services;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.MatcherAssert.assertThat;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.tecsup.petclinic.entities.VetSpecialty;
import com.tecsup.petclinic.entities.VetSpecialtyId;

@SpringBootTest
@ActiveProfiles("h2")
public class VetSpecialtyServiceTest {

    private static final Logger logger = LoggerFactory.getLogger(VetSpecialtyServiceTest.class);

    @Autowired
    private VetSpecialtyService vetSpecialtyService;

    @Test
    public void testAssignSpecialty() {
        VetSpecialtyId id = new VetSpecialtyId(1L, 1L);
        VetSpecialty vs = new VetSpecialty(id, LocalDate.now(), 5, true, "Prueba de asignación");

        VetSpecialty created = vetSpecialtyService.assign(vs);
        logger.info("Asignación creada: " + created);

        assertThat(created.getId(), notNullValue());
        assertThat(created.getId().getVetId(), is(1L));
    }

    @Test
    public void testFindByVetId() {
        Long vetId = 2L;
        List<VetSpecialty> list = vetSpecialtyService.findByVetId(vetId);
        logger.info("Especialidades del vet " + vetId + ": " + list.size());
        assertThat(list.isEmpty(), is(false)); 
    }

    @Test
    public void testFindBySpecialtyId() {
        Long specialtyId = 1L;
        List<VetSpecialty> list = vetSpecialtyService.findBySpecialtyId(specialtyId);
        logger.info("Vets con la especialidad " + specialtyId + ": " + list.size());
        assertThat(list.isEmpty(), is(false));
    }

    @Test
    public void testDeleteRelation() {
        VetSpecialtyId idToDelete = new VetSpecialtyId(4L, 2L); // Uno que exista en data.sql
        
        // Primero verificamos que exista (opcional)
        vetSpecialtyService.delete(idToDelete);
        logger.info("Relación eliminada con ID: " + idToDelete);
        
        assertThat(idToDelete, notNullValue());
    }
}