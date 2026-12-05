package com.tecsup.petclinic.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VetSpecialtyId implements Serializable {

    @Column(name = "vet_id")
    private Long vetId;

    @Column(name = "specialty_id")
    private Long specialtyId;
}