package com.alvaro.clinica.modelo;

import java.time.LocalDateTime;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "revision")
@DiscriminatorValue("REVISION")
@PrimaryKeyJoinColumn(name = "idCita")
public class Revision extends Cita {

	protected Revision() {
	}

	public Revision(LocalDateTime fechaHora, String anotacion, Tratamiento tratamiento, Enfermero enfermero) {
		super(fechaHora, anotacion, tratamiento, enfermero);
	}
}
