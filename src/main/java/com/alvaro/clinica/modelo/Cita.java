package com.alvaro.clinica.modelo;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "cita")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "tipo", discriminatorType = DiscriminatorType.STRING)
public abstract class Cita {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	protected Long idCita;

	@Column(nullable = false)
	protected LocalDateTime fechaHora;

	@Column(nullable = false, columnDefinition = "TEXT")
	protected String anotacion;

	@ManyToOne(optional = false)
	@JoinColumn(name = "idTratamiento")
	protected Tratamiento tratamiento;

	@ManyToOne(optional = false)
	@JoinColumn(name = "idEmpleado")
	protected Enfermero enfermero;

	protected Cita() {
	}

	public Cita(LocalDateTime fechaHora, String anotacion, Tratamiento tratamiento, Enfermero enfermero) {
		this.fechaHora = fechaHora;
		this.anotacion = anotacion;
		this.tratamiento = tratamiento;
		this.enfermero = enfermero;
	}

	public Long getIdCita() {
		return idCita;
	}

	public void setIdCita(Long idCita) {
		this.idCita = idCita;
	}

	public LocalDateTime getFechaHora() {
		return fechaHora;
	}

	public void setFechaHora(LocalDateTime fechaHora) {
		this.fechaHora = fechaHora;
	}

	public String getAnotacion() {
		return anotacion;
	}

	public void setAnotacion(String anotacion) {
		this.anotacion = anotacion;
	}

	public Tratamiento getTratamiento() {
		return tratamiento;
	}

	public void setTratamiento(Tratamiento tratamiento) {
		this.tratamiento = tratamiento;
	}

	public Enfermero getEnfermero() {
		return enfermero;
	}

	public void setEnfermero(Enfermero enfermero) {
		this.enfermero = enfermero;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof Cita otro)) {
			return false;
		}
		// Dos objetos son iguales si tienen el mismo id (los nuevos, sin id, nunca)
		return getIdCita() != null && getIdCita().equals(otro.getIdCita());
	}

	@Override
	public int hashCode() {
		// Constante para que no cambie al guardarlo y recibir el id
		return Cita.class.hashCode();
	}
}
