
package com.alvaro.clinica;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import com.alvaro.clinica.config.StageManager;
import com.alvaro.clinica.view.FxmlView;

import javafx.application.Application;
import javafx.stage.Stage;


/**
 * Clase principal de la aplicación.
 * Arranca primero Spring Boot y después la interfaz JavaFX.
 *
 * @author Alvaro Blanco Marcos
 * @version 1.0
 */

@SpringBootApplication

public class ClinicaApplication extends Application {
	
	protected ConfigurableApplicationContext springContext;
	protected StageManager stageManager;
	
	/**
	 * Arranca Spring antes de abrir ninguna ventana.
	 */
	
	@Override
	public void init() throws Exception{
		springContext = springBootApplicationContext();
		
	}
	
	public static void main(final String[] args) {
		Application.launch(args);
	}
	
	@Override
	public void start(Stage primaryStage) throws Exception {
		stageManager = springContext.getBean(StageManager.class, primaryStage);
		displayInitialScene();

	}
	
	protected void displayInitialScene() {
		stageManager.switchScene(FxmlView.LOGIN);
	}
	
	private ConfigurableApplicationContext springBootApplicationContext() {
		SpringApplicationBuilder builder = new SpringApplicationBuilder(ClinicaApplication.class);
		String[] args = getParameters().getRaw().stream().toArray(String[]::new);
		return builder.run(args);
	}

}
