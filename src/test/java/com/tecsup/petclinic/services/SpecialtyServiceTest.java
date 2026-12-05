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

import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.exception.SpecialtyNotFoundException;

@SpringBootTest
@ActiveProfiles("h2")
public class SpecialtyServiceTest {

	private static final Logger logger = LoggerFactory.getLogger(SpecialtyServiceTest.class);

	@Autowired
	private SpecialtyService specialtyService;

	@Test
	public void testFindSpecialtyById() {
		long ID = 1;
		String NAME = "radiology"; // Ajusta esto si tu data.sql tiene otro nombre
		Specialty specialty = null;
		try {
			specialty = specialtyService.findById(ID);
		} catch (SpecialtyNotFoundException e) {
			assertThat(e.getMessage(), false);
		}
		logger.info("Specialty: " + specialty);
		assertThat(specialty.getName(), is(NAME));
	}

	@Test
	public void testCreateSpecialty() {
		String NAME = "Cardiología";

		Specialty specialty = new Specialty();
		specialty.setName(NAME);

		Specialty specCreated = specialtyService.create(specialty);
		logger.info("Specialty Creada: " + specCreated);

		assertThat(specCreated.getId(), notNullValue());
		assertThat(specCreated.getName(), is(NAME));
	}

	@Test
	public void testUpdateSpecialty() {
		String NAME = "Dermatología";
		Specialty specialty = new Specialty();
		specialty.setName(NAME);

		Specialty specCreated = specialtyService.create(specialty);
		long create_id = specCreated.getId();

		specCreated.setName("Dermatología Avanzada");

		Specialty specUpdated = specialtyService.update(specCreated);
		logger.info("Specialty Actualizada: " + specUpdated);

		assertThat(specUpdated.getId(), is(create_id));
		assertThat(specUpdated.getName(), is("Dermatología Avanzada"));
	}

	@Test
	public void testDeleteSpecialty() {
		Specialty specialty = new Specialty();
		specialty.setName("Temporal");

		specialty = specialtyService.create(specialty);

		try {
			specialtyService.delete(specialty.getId());
		} catch (SpecialtyNotFoundException e) {
			assertThat(e.getMessage(), false);
		}

		try {
			specialtyService.findById(specialty.getId());
			assertThat(true, is(false));
		} catch (SpecialtyNotFoundException e) {
			assertThat(true, is(true));
		}
	}
}