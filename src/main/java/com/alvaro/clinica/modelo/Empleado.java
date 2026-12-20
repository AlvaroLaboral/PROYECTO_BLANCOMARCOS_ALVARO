package com.alvaro.clinica.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Table(name = "empleado")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "perfil", discriminatorType = DiscriminatorType.STRING)
public abstract class Empleado {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	protected Long idEmpleado;

	@Column(nullable = false, length = 50)
	protected String nombre;

	@Column(nullable = false, length = 50)
	protected String apellido1;

	@Column(length = 50)
	protected String apellido2;

	@Column(length = 15)
	protected String telefono;

	@Column(length = 100)
	protected String email;

	@Column(nullable = false, unique = true, length = 9)
	protected String nifNie;

	@Column(length = 150)
	protected String direccion;

	@Column(nullable = false, unique = true, length = 30)
	protected String usuario;

	@Column(nullable = false, length = 30)
	protected String password;

	protected Empleado() {
	}

	public Empleado(String nombre, String apellido1, String apellido2, String telefono, String email, String nifNie,
			String direccion, String usuario, String password) {
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.telefono = telefono;
		this.email = email;
		this.nifNie = nifNie;
		this.direccion = direccion;
		this.usuario = usuario;
		this.password = password;
	}

	public String getNombreCompleto() {
		return nombre + " " + apellido1 + (apellido2 == null || apellido2.isBlank() ? "" : " " + apellido2);
	}

	public Long getIdEmpleado() {
		return idEmpleado;
	}

	public void setIdEmpleado(Long idEmpleado) {
		this.idEmpleado = idEmpleado;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido1() {
		return apellido1;
	}

	public void setApellido1(String apellido1) {
		this.apellido1 = apellido1;
	}

	public String getApellido2() {
		return apellido2;
	}

	public void setApellido2(String apellido2) {
		this.apellido2 = apellido2;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNifNie() {
		return nifNie;
	}

	public void setNifNie(String nifNie) {
		this.nifNie = nifNie;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof Empleado otro)) {
			return false;
		}
		// Dos objetos son iguales si tienen el mismo id (los nuevos, sin id, nunca)
		return getIdEmpleado() != null && getIdEmpleado().equals(otro.getIdEmpleado());
	}

	@Override
	public int hashCode() {
		// Constante para que no cambie al guardarlo y recibir el id
		return Empleado.class.hashCode();
	}
}
