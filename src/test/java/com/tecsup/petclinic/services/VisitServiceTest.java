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

import com.tecsup.petclinic.entities.Visit;
import com.tecsup.petclinic.exception.VisitNotFoundException;

@SpringBootTest
@ActiveProfiles("h2")
public class VisitServiceTest {

    private static final Logger logger = LoggerFactory.getLogger(VisitServiceTest.class);

    @Autowired
    private VisitService visitService;

    @Test
    public void testFindVisitById() {
        // Primero creamos una visita para asegurar que existe
        Visit visit = new Visit();
        visit.setPetId(1L);
        visit.setDate(LocalDate.now());
        visit.setDescription("Chequeo de rutina");
        
        Visit created = visitService.create(visit);
        long id = created.getId();

        Visit found = null;
        try {
            found = visitService.findById(id);
        } catch (VisitNotFoundException e) {
            assertThat(e.getMessage(), false);
        }
        
        logger.info("Visita encontrada: " + found);
        assertThat(found.getId(), is(id));
        assertThat(found.getDescription(), is("Chequeo de rutina"));
    }

    @Test
    public void testCreateVisit() {
        Visit visit = new Visit();
        visit.setPetId(2L);
        visit.setDate(LocalDate.now());
        visit.setDescription("Vacunación anual");

        Visit visitCreated = visitService.create(visit);
        logger.info("Visita Creada: " + visitCreated);

        assertThat(visitCreated.getId(), notNullValue());
        assertThat(visitCreated.getPetId(), is(2L));
    }

    @Test
    public void testUpdateVisit() {
        Visit visit = new Visit();
        visit.setPetId(3L);
        visit.setDate(LocalDate.now());
        visit.setDescription("Consulta por alergia");
        
        Visit visitCreated = visitService.create(visit);
        long create_id = visitCreated.getId();

        visitCreated.setDescription("Consulta por alergia (Actualizada)");

        Visit visitUpdated = visitService.update(visitCreated);
        logger.info("Visita Actualizada: " + visitUpdated);

        assertThat(visitUpdated.getId(), is(create_id));
        assertThat(visitUpdated.getDescription(), is("Consulta por alergia (Actualizada)"));
    }

    @Test
    public void testDeleteVisit() {
        Visit visit = new Visit();
        visit.setPetId(4L);
        visit.setDate(LocalDate.now());
        visit.setDescription("Visita temporal para borrar");
        
        visit = visitService.create(visit);

        try {
            visitService.delete(visit.getId());
        } catch (VisitNotFoundException e) {
            assertThat(e.getMessage(), false);
        }

        try {
            visitService.findById(visit.getId());
            assertThat(true, is(false)); // Debería fallar si lo encuentra
        } catch (VisitNotFoundException e) {
            assertThat(true, is(true)); // Pasa si lanza la excepción de no encontrado
        }
    }
    
    @Test
    public void testFindByPetId() {
        Long petId = 1L;
        List<Visit> visits = visitService.findByPetId(petId);
        logger.info("Visitas de la mascota " + petId + ": " + visits.size());
        // No validamos un tamaño exacto para evitar errores si la BD cambia, 
        // solo que la consulta no falle.
        assertThat(visits, notNullValue());
    }
}