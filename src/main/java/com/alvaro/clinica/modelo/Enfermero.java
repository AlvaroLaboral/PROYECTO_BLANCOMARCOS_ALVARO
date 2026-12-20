package com.alvaro.clinica.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "enfermero")
@DiscriminatorValue("ENFERMERIA")
@PrimaryKeyJoinColumn(name = "idEmpleado")
public class Enfermero extends Empleado {

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Categoria categoria;

	protected Enfermero() {
	}

	public Enfermero(String nombre, String apellido1, String apellido2, String telefono, String email, String nifNie,
			String direccion, String usuario, String password, Categoria categoria) {
		super(nombre, apellido1, apellido2, telefono, email, nifNie, direccion, usuario, password);
		this.categoria = categoria;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
}
