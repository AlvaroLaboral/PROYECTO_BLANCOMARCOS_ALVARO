package com.alvaro.clinica.controller;




import org.springframework.stereotype.Controller;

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

    }

    @FXML
    void onSalir(ActionEvent event) {
        Platform.exit();
    }
    
   
    
    




    
}

