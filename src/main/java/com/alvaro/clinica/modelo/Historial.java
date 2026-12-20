package com.alvaro.clinica.modelo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "historial")
public class Historial {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long numHistoria;

	@Column(length = 255)
	private String descripcion;

	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "historial_alergia", joinColumns = @JoinColumn(name = "numHistoria"))
	@Column(name = "idAlergia")
	private Set<Long> idsAlergias = new HashSet<>();

	@Transient
	private List<Alergia> alergias = new ArrayList<>();

	protected Historial() {
	}

	public Historial(String descripcion) {
		this.descripcion = descripcion;
	}

	public Long getNumHistoria() {
		return numHistoria;
	}

	public void setNumHistoria(Long numHistoria) {
		this.numHistoria = numHistoria;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<Long> getIdsAlergias() {
		return idsAlergias;
	}

	public void setIdsAlergias(Set<Long> idsAlergias) {
		this.idsAlergias = idsAlergias;
	}

	public List<Alergia> getAlergias() {
		return alergias;
	}

	public void setAlergias(List<Alergia> alergias) {
		this.alergias = alergias;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof Historial otro)) {
			return false;
		}
		// Dos objetos son iguales si tienen el mismo id (los nuevos, sin id, nunca)
		return getNumHistoria() != null && getNumHistoria().equals(otro.getNumHistoria());
	}

	@Override
	public int hashCode() {
		// Constante para que no cambie al guardarlo y recibir el id
		return Historial.class.hashCode();
	}
}
