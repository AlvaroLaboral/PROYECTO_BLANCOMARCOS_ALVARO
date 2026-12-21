package com.alvaro.clinica.controller;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import com.alvaro.clinica.config.StageManager;
import com.alvaro.clinica.modelo.Intervencion;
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
import javafx.scene.control.cell.PropertyValueFactory;

@Controller
public class CirugiaController {

	@Autowired
	private SesionService sesionService;

	@Lazy
	@Autowired
	private StageManager stageManager;

	@FXML
	private Button btnVerHistorial;

	@FXML
	private CheckMenuItem cmiBarraEstado;

	@FXML
	private TableView<Intervencion> tblCitas;

	@FXML
	private TableColumn<Intervencion, LocalTime> colHora;

	@FXML
	private TableColumn<Intervencion, String> colPaciente;

	@FXML
	private TableColumn<Intervencion, Integer> colDuracion;

	@FXML
	private TableColumn<Intervencion, String> colTratamiento;

	@FXML
	private Label lblCitas;

	@FXML
	private Label lblSesion;

	@FXML
	private Menu menuArchivo;

	@FXML
	private Menu menuIntervenciones;

	@FXML
	private Menu menuAyuda;

	@FXML
	private MenuItem miHistorial;

	@FXML
	private MenuItem miCerrarSesion;

	@FXML
	private MenuItem miSalir;

	@FXML
	private MenuItem miAcercaDe;

	@FXML
	public void initialize() {
		Sesion sesion = sesionService.getSesionActual();
		lblSesion.setText("Sesión: " + sesion.getNombre() + " (Cirugía)");
		lblCitas.setText("0 intervenciones");

		colHora.setCellValueFactory(fila -> new SimpleObjectProperty<>(
				fila.getValue().getFechaHora().toLocalTime()));

		colPaciente.setCellValueFactory(fila -> new SimpleStringProperty(
				fila.getValue().getTratamiento().getPaciente().getNombreCompleto()));

		colDuracion.setCellValueFactory(new PropertyValueFactory<>("duracionMin"));

		colTratamiento.setCellValueFactory(fila -> new SimpleStringProperty(
				fila.getValue().getTratamiento().getNombre()));
	}

	@FXML
	void onHistorial(ActionEvent event) {

	}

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