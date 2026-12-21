package com.alvaro.clinica.controller;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import com.alvaro.clinica.config.StageManager;
import com.alvaro.clinica.modelo.Sesion;
import com.alvaro.clinica.services.SesionService;
import com.alvaro.clinica.view.FxmlView;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;


@Controller
public class LoginController {

    @FXML
    private Button btnEntrar;

    @FXML
    private Button btnSalir;

    @FXML
    private Label lblContrasenia;

    @FXML
    private Label lblIncorrecto;

    @FXML
    private Label lblUsuario;

    @FXML
    private PasswordField pswContrasenia;

    @FXML
    private TextField txtUsuario;

    @FXML
	void onEntrar(ActionEvent event) {
		String usuario = txtUsuario.getText().trim();
		String password = pswContrasenia.getText();

		if (usuario.isBlank()) {
			lblIncorrecto.setText("Introduce el nombre de usuario.");
			txtUsuario.requestFocus();
			return;
		}
		if (password.isBlank()) {
			lblIncorrecto.setText("Introduce la contraseña.");
			pswContrasenia.requestFocus();
			return;
		}

		Sesion sesion = sesionService.login(usuario, password);
		if (sesion == null) {
			lblIncorrecto.setText("Usuario o contraseña incorrectos. Revisa los datos y vuelve a intentarlo.");
			pswContrasenia.clear();
			pswContrasenia.requestFocus();
			return;
		}

		switch (sesion.getPerfil()) {
			case ADMIN -> stageManager.switchScene(FxmlView.ADMIN);
			case SECRETARIADO -> stageManager.switchScene(FxmlView.SECRETARIADO);
			case ENFERMERIA -> stageManager.switchScene(FxmlView.ENFERMERIA);
			case CIRUGIA -> stageManager.switchScene(FxmlView.CIRUGIA);
			default -> lblIncorrecto.setText("Este perfil no tiene acceso a la aplicación.");
		}
	}

    @FXML
    void onSalir(ActionEvent event) {
        Platform.exit();
    }
    
   
	@Autowired
	private SesionService sesionService;

	@Lazy
	@Autowired
	private StageManager stageManager;
    




    
}

