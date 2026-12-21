package com.alvaro.clinica.controller;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import com.alvaro.clinica.config.StageManager;
import com.alvaro.clinica.modelo.Cita;
import com.alvaro.clinica.modelo.Sesion;
import com.alvaro.clinica.services.SesionService;
import com.alvaro.clinica.view.FxmlView;

import javafx.application.Platform;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

@Controller
public class SecretariadoController {

	@FXML
	public void initialize() {
		Sesion sesion = sesionService.getSesionActual();
		lblSesion.setText("Sesión: " + sesion.getNombre() + " (Secretariado)");

		colPaciente.setCellValueFactory(
				fila -> new SimpleStringProperty(fila.getValue().getTratamiento().getPaciente().getNombreCompleto()));

		colHora.setCellValueFactory(fila -> new SimpleObjectProperty<>(fila.getValue().getFechaHora().toLocalTime()));
	}

	@FXML
	private Button btnNuevaCita;

	@FXML
	private CheckMenuItem cmiBarraEstado;

	@FXML
	private TableColumn<Cita, String> colEstado;

	@FXML
	private TableColumn<Cita, LocalTime> colHora;

	@FXML
	private TableColumn<Cita, String> colMedico;

	@FXML
	private TableColumn<Cita, String> colPaciente;

	@FXML
	private Label lblCitas;

	@FXML
	private Label lblSesion;

	@FXML
	private Menu menuArchivo;

	@FXML
	private Menu menuAyuda;

	@FXML
	private Menu menuUsuarios;

	@FXML
	private MenuItem miAcercaDe;

	@FXML
	private MenuItem miAnularCita;

	@FXML
	private MenuItem miCerrarSesion;

	@FXML
	private MenuItem miNuevaCita;

	@FXML
	private MenuItem miSalir;

	@FXML
	private TableView<Cita> tblCitas;

	@Autowired
	private SesionService sesionService;

	@Lazy
	@Autowired
	private StageManager stageManager;

	@FXML
	void onCerrarSesion(ActionEvent event) {
		sesionService.cerrarSesion();
		stageManager.switchScene(FxmlView.LOGIN);
	}

	@FXML
	void onSalir(ActionEvent event) {
		Platform.exit();
	}

}
