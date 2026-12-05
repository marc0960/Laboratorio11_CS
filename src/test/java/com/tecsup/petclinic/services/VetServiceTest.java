package com.tecsup.petclinic.services;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.MatcherAssert.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.tecsup.petclinic.entities.Vet;
import com.tecsup.petclinic.exception.VetNotFoundException;

@SpringBootTest
@ActiveProfiles("h2")
public class VetServiceTest {

    private static final Logger logger = LoggerFactory.getLogger(VetServiceTest.class);

    @Autowired
    private VetService vetService;

    @Test
    public void testFindVetById() {
        long ID = 1;
        String FIRST_NAME = "James"; // Si falla, cambia el nombre según tu data.sql
        Vet vet = null;
        try {
            vet = vetService.findById(ID);
        } catch (VetNotFoundException e) {
            assertThat(e.getMessage(), false);
        }
        logger.info("Vet: " + vet);
        assertThat(vet.getFirstName(), is(FIRST_NAME));
    }

    @Test
    public void testCreateVet() {
        String FIRST_NAME = "Gregory";
        String LAST_NAME = "House";

        Vet vet = new Vet();
        vet.setFirstName(FIRST_NAME);
        vet.setLastName(LAST_NAME);

        Vet vetCreated = vetService.create(vet);
        logger.info("Vet Creado: " + vetCreated);

        assertThat(vetCreated.getId(), notNullValue());
        assertThat(vetCreated.getFirstName(), is(FIRST_NAME));
    }

    @Test
    public void testUpdateVet() {
        String FIRST_NAME = "Meredith";
        String LAST_NAME = "Grey";

        Vet vet = new Vet();
        vet.setFirstName(FIRST_NAME);
        vet.setLastName(LAST_NAME);

        Vet vetCreated = vetService.create(vet);
        long create_id = vetCreated.getId();

        vetCreated.setFirstName("Meredith Actualizada");

        Vet vetUpdated = vetService.update(vetCreated);
        logger.info("Vet Actualizado: " + vetUpdated);

        assertThat(vetUpdated.getId(), is(create_id));
        assertThat(vetUpdated.getFirstName(), is("Meredith Actualizada"));
    }

    @Test
    public void testDeleteVet() {
        Vet vet = new Vet();
        vet.setFirstName("Temporal");
        vet.setLastName("ParaBorrar");

        vet = vetService.create(vet);

        try {
            vetService.delete(vet.getId());
        } catch (VetNotFoundException e) {
            assertThat(e.getMessage(), false);
        }

        try {
            vetService.findById(vet.getId());
            assertThat(true, is(false));
        } catch (VetNotFoundException e) {
            assertThat(true, is(true));
        }
    }
}