package com.tecsup.petclinic.services;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.tecsup.petclinic.entities.Type;
import com.tecsup.petclinic.exception.TypeNotFoundException;

@SpringBootTest
@ActiveProfiles("h2")
public class TypeServiceTest {

    private static final Logger logger = LoggerFactory.getLogger(TypeServiceTest.class);

    @Autowired
    private TypeService typeService;

    @Test
    public void testFindTypeById() {
        // Creamos un tipo primero para no depender de los datos del data.sql
        Type type = new Type();
        type.setName("hamster");
        Type created = typeService.create(type);
        long id = created.getId();

        Type found = null;
        try {
            found = typeService.findById(id);
        } catch (TypeNotFoundException e) {
            assertThat(e.getMessage(), false);
        }
        
        logger.info("Tipo encontrado: " + found);
        assertThat(found.getName(), is("hamster"));
    }

    @Test
    public void testCreateType() {
        String NAME = "lizard";

        Type type = new Type();
        type.setName(NAME);

        Type typeCreated = typeService.create(type);
        logger.info("Tipo Creado: " + typeCreated);

        assertThat(typeCreated.getId(), notNullValue());
        assertThat(typeCreated.getName(), is(NAME));
    }

    @Test
    public void testUpdateType() {
        Type type = new Type();
        type.setName("dog");
        
        Type typeCreated = typeService.create(type);
        long create_id = typeCreated.getId();

        typeCreated.setName("doggy");

        Type typeUpdated = typeService.update(typeCreated);
        logger.info("Tipo Actualizado: " + typeUpdated);

        assertThat(typeUpdated.getId(), is(create_id));
        assertThat(typeUpdated.getName(), is("doggy"));
    }

    @Test
    public void testDeleteType() {
        Type type = new Type();
        type.setName("bird");
        
        type = typeService.create(type);

        try {
            typeService.delete(type.getId());
        } catch (TypeNotFoundException e) {
            assertThat(e.getMessage(), false);
        }

        try {
            typeService.findById(type.getId());
            assertThat(true, is(false)); // Falla si lo encuentra
        } catch (TypeNotFoundException e) {
            assertThat(true, is(true)); // Pasa si lanza la excepción
        }
    }
}