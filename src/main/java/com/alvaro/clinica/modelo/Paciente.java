package com.alvaro.clinica.modelo;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "paciente")
public class Paciente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idPaciente;

	@Column(nullable = false, length = 50)
	private String nombre;

	@Column(nullable = false, length = 50)
	private String apellido1;

	@Column(length = 50)
	private String apellido2;

	@Column(nullable = false)
	private LocalDate fechaNacimiento;

	@Column(length = 15)
	private String telefono;

	@Column(length = 100)
	private String email;

	@Column(length = 150)
	private String direccion;

	@Column(nullable = false, unique = true, length = 9)
	private String nifNie;

	@Column(unique = true, length = 30)
	private String usuario;

	@Column(length = 30)
	private String password;

	@OneToOne(cascade = CascadeType.ALL, optional = false)
	@JoinColumn(name = "numHistoria", nullable = false, unique = true)
	private Historial historial;

	protected Paciente() {
	}

	public Paciente(String nombre, String apellido1, String apellido2, LocalDate fechaNacimiento, String telefono,
			String email, String direccion, String nifNie, Historial historial) {
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.fechaNacimiento = fechaNacimiento;
		this.telefono = telefono;
		this.email = email;
		this.direccion = direccion;
		this.nifNie = nifNie;
		this.historial = historial;
	}

	public String getNombreCompleto() {
		return nombre + " " + apellido1 + (apellido2 == null || apellido2.isBlank() ? "" : " " + apellido2);
	}

	public Long getIdPaciente() {
		return idPaciente;
	}

	public void setIdPaciente(Long idPaciente) {
		this.idPaciente = idPaciente;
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

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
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

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getNifNie() {
		return nifNie;
	}

	public void setNifNie(String nifNie) {
		this.nifNie = nifNie;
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

	public Historial getHistorial() {
		return historial;
	}

	public void setHistorial(Historial historial) {
		this.historial = historial;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof Paciente otro)) {
			return false;
		}
		// Dos objetos son iguales si tienen el mismo id (los nuevos, sin id, nunca)
		return getIdPaciente() != null && getIdPaciente().equals(otro.getIdPaciente());
	}

	@Override
	public int hashCode() {
		// Constante para que no cambie al guardarlo y recibir el id
		return Paciente.class.hashCode();
	}
}
