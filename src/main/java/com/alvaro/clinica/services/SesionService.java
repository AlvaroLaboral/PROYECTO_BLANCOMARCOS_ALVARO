package com.alvaro.clinica.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.alvaro.clinica.modelo.Cirujano;
import com.alvaro.clinica.modelo.Empleado;
import com.alvaro.clinica.modelo.Enfermero;
import com.alvaro.clinica.modelo.Perfil;
import com.alvaro.clinica.modelo.Secretario;
import com.alvaro.clinica.modelo.Sesion;
import com.alvaro.clinica.repositorios.EmpleadoRepository;

@Service
public class SesionService {

	@Autowired
	private EmpleadoRepository empleadoRepository;

	@Value("${admin.usuario}")
	private String adminUsuario;

	@Value("${admin.password}")
	private String adminPassword;

	private Sesion sesionActual;

	public Sesion login(String usuario, String password) {
		if (adminUsuario.equals(usuario) && adminPassword.equals(password)) {
			sesionActual = new Sesion(usuario, "Administrador", Perfil.ADMIN);
			return sesionActual;
		}

		Optional<Empleado> encontrado = empleadoRepository.findByUsuario(usuario);
		if (encontrado.isEmpty() || !encontrado.get().getPassword().equals(password)) {
			return null;
		}

		Empleado empleado = encontrado.get();
		sesionActual = new Sesion(usuario, empleado.getNombreCompleto(), perfilDe(empleado));
		return sesionActual;
	}

	public Sesion getSesionActual() {
		return sesionActual;
	}

	public void cerrarSesion() {
		sesionActual = null;
	}

	private Perfil perfilDe(Empleado empleado) {
		if (empleado instanceof Secretario) {
			return Perfil.SECRETARIADO;
		}
		if (empleado instanceof Enfermero) {
			return Perfil.ENFERMERIA;
		}
		if (empleado instanceof Cirujano) {
			return Perfil.CIRUGIA;
		}
		return Perfil.INVITADO;
	}
}