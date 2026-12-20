package com.alvaro.clinica.modelo;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "cirujano")
@DiscriminatorValue("CIRUGIA")
@PrimaryKeyJoinColumn(name = "idEmpleado")
public class Cirujano extends Empleado {

	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "cirujano_especialidad", joinColumns = @JoinColumn(name = "idEmpleado"))
	@Column(name = "idEspecialidad")
	@Convert(converter = EspecialidadConverter.class)
	private List<Especialidad> especialidades = new ArrayList<>();

	protected Cirujano() {
	}

	public Cirujano(String nombre, String apellido1, String apellido2, String telefono, String email, String nifNie,
			String direccion, String usuario, String password, List<Especialidad> especialidades) {
		super(nombre, apellido1, apellido2, telefono, email, nifNie, direccion, usuario, password);
		this.especialidades = especialidades;
	}

	public List<Especialidad> getEspecialidades() {
		return especialidades;
	}

	public void setEspecialidades(List<Especialidad> especialidades) {
		this.especialidades = especialidades;
	}
}
