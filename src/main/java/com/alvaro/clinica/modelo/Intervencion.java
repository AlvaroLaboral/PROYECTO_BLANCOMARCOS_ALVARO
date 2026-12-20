package com.alvaro.clinica.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "intervencion")
@DiscriminatorValue("INTERVENCION")
@PrimaryKeyJoinColumn(name = "idCita")
public class Intervencion extends Cita {

	@Column(nullable = false)
	private Integer duracionMin;

	@ManyToMany
	@JoinTable(name = "intervencion_cirujano", joinColumns = @JoinColumn(name = "idCita"),
			inverseJoinColumns = @JoinColumn(name = "idEmpleado"))
	private List<Cirujano> cirujanos = new ArrayList<>();

	protected Intervencion() {
	}

	public Intervencion(LocalDateTime fechaHora, String anotacion, Tratamiento tratamiento, Enfermero enfermero,
			Integer duracionMin, List<Cirujano> cirujanos) {
		super(fechaHora, anotacion, tratamiento, enfermero);
		this.duracionMin = duracionMin;
		this.cirujanos = cirujanos;
	}

	public Integer getDuracionMin() {
		return duracionMin;
	}

	public void setDuracionMin(Integer duracionMin) {
		this.duracionMin = duracionMin;
	}

	public List<Cirujano> getCirujanos() {
		return cirujanos;
	}

	public void setCirujanos(List<Cirujano> cirujanos) {
		this.cirujanos = cirujanos;
	}
}
