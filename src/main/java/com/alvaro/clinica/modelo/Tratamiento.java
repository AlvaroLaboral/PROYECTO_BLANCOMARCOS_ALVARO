package com.alvaro.clinica.modelo;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tratamiento")
public class Tratamiento {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idTratamiento;

	@Column(nullable = false, length = 100)
	private String nombre;

	@Column(nullable = false)
	private LocalDate fechaInicio;

	@Column(nullable = false)
	private boolean consentimiento;

	@ManyToOne(optional = false)
	@JoinColumn(name = "idPaciente")
	private Paciente paciente;

	protected Tratamiento() {
	}

	public Tratamiento(Paciente paciente, String nombre, LocalDate fechaInicio, boolean consentimiento) {
		this.paciente = paciente;
		this.nombre = nombre;
		this.fechaInicio = fechaInicio;
		this.consentimiento = consentimiento;
	}

	public Long getIdTratamiento() {
		return idTratamiento;
	}

	public void setIdTratamiento(Long idTratamiento) {
		this.idTratamiento = idTratamiento;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public boolean isConsentimiento() {
		return consentimiento;
	}

	public void setConsentimiento(boolean consentimiento) {
		this.consentimiento = consentimiento;
	}

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof Tratamiento otro)) {
			return false;
		}
		// Dos objetos son iguales si tienen el mismo id (los nuevos, sin id, nunca)
		return getIdTratamiento() != null && getIdTratamiento().equals(otro.getIdTratamiento());
	}

	@Override
	public int hashCode() {
		// Constante para que no cambie al guardarlo y recibir el id
		return Tratamiento.class.hashCode();
	}
}
