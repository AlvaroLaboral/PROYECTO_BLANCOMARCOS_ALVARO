package com.alvaro.clinica.config;

import java.io.IOException;
import java.util.ResourceBundle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

/**
 * Carga los ficheros FXML y hace que sus controladores los cree Spring.
 * Así JavaFX y Spring pueden funcionar juntos y los @Autowired de los
 * controladores funcionan.
 */
@Component
public class SpringFXMLLoader {

	private final ResourceBundle resourceBundle;
	private final ApplicationContext context;

	@Autowired
	public SpringFXMLLoader(ApplicationContext context, ResourceBundle resourceBundle) {
		this.resourceBundle = resourceBundle;
		this.context = context;
	}

	/**
	 * Carga un FXML.
	 *
	 * @param fxmlPath ruta del FXML dentro de resources, por ejemplo "/fxml/Login.fxml"
	 * @return el nodo raíz de la vista
	 * @throws IOException si no se puede leer el fichero
	 */
	public Parent load(String fxmlPath) throws IOException {
		FXMLLoader loader = new FXMLLoader();
		// Spring crea el controlador en vez de hacer new
		loader.setControllerFactory(context::getBean);
		loader.setResources(resourceBundle);
		loader.setLocation(getClass().getResource(fxmlPath));
		return loader.load();
	}
}
