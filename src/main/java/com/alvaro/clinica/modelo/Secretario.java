package com.alvaro.clinica.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "secretario")
@DiscriminatorValue("SECRETARIADO")
@PrimaryKeyJoinColumn(name = "idEmpleado")
public class Secretario extends Empleado {

	@Column(nullable = false)
	private Integer aniosExperiencia;

	protected Secretario() {
	}

	public Secretario(String nombre, String apellido1, String apellido2, String telefono, String email, String nifNie,
			String direccion, String usuario, String password, Integer aniosExperiencia) {
		super(nombre, apellido1, apellido2, telefono, email, nifNie, direccion, usuario, password);
		this.aniosExperiencia = aniosExperiencia;
	}

	public Integer getAniosExperiencia() {
		return aniosExperiencia;
	}

	public void setAniosExperiencia(Integer aniosExperiencia) {
		this.aniosExperiencia = aniosExperiencia;
	}
}
