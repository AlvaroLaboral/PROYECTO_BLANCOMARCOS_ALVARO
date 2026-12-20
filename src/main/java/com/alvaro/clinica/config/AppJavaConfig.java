package com.alvaro.clinica.config;

import java.io.IOException;
import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

import javafx.stage.Stage;

/**
 * Configuración de Spring: crea los objetos que no son clases propias
 * del proyecto (el ResourceBundle y el StageManager).
 */
@Configuration
public class AppJavaConfig {

	@Autowired
	SpringFXMLLoader springFXMLLoader;

	/**
	 * Fichero Bundle.properties con los títulos de las ventanas.
	 *
	 * @return el ResourceBundle cargado
	 */
	@Bean
	public ResourceBundle resourceBundle() {
		return ResourceBundle.getBundle("Bundle");
	}

	/**
	 * Crea el StageManager. Es @Lazy porque la ventana (Stage) la crea JavaFX
	 * después de arrancar Spring.
	 *
	 * @param stage ventana principal de JavaFX
	 * @return el StageManager
	 * @throws IOException si falla la carga
	 */
	@Bean
	@Lazy(value = true)
	public StageManager stageManager(Stage stage) throws IOException {
		return new StageManager(springFXMLLoader, stage);
	}
}
