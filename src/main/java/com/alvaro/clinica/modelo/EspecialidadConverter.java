package com.alvaro.clinica.modelo;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class EspecialidadConverter implements AttributeConverter<Especialidad, Long> {

	@Override
	public Long convertToDatabaseColumn(Especialidad especialidad) {
		return especialidad == null ? null : (long) especialidad.getId();
	}

	@Override
	public Especialidad convertToEntityAttribute(Long id) {
		return id == null ? null : Especialidad.porId(id.intValue());
	}
}
