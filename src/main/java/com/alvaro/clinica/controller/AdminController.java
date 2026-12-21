package com.alvaro.clinica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import com.alvaro.clinica.config.StageManager;
import com.alvaro.clinica.modelo.Empleado;
import com.alvaro.clinica.repositorios.EmpleadoRepository;
import com.alvaro.clinica.services.SesionService;
import com.alvaro.clinica.view.FxmlView;

import javafx.application.Platform;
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
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

@Controller

public class AdminController {

	@FXML
	public void initialize() {
		colUsuario.setCellValueFactory(new PropertyValueFactory<>("usuario"));
		colNombre.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
		colRol.setCellValueFactory(fila -> new SimpleStringProperty(fila.getValue().getClass().getSimpleName()));

		List<Empleado> empleados = empleadoRepository.findAll();
		tblUsuarios.getItems().setAll(empleados);

		lblUsuarios.setText(empleados.size() + (empleados.size() == 1 ? " usuario" : " usuarios"));
		lblSesion.setText("Sesión: " + sesionService.getSesionActual().getUsuario() + " (Administración)");
	}

	@FXML
	private Button btnEliminar;

	@FXML
	private Button btnNuevoUsuario;

	@FXML
	private CheckMenuItem cmiBarraEstado;

	@FXML
	private TableColumn<Empleado, String> colActivo;

	@FXML
	private TableColumn<Empleado, String> colNombre;

	@FXML
	private TableColumn<Empleado, String> colRol;

	@FXML
	private TableColumn<Empleado, String> colUsuario;

	@FXML
	private Label lblSesion;

	@FXML
	private Label lblUsuarios;

	@FXML
	private Menu menuArchivo;

	@FXML
	private Menu menuAyuda;

	@FXML
	private Menu menuUsuarios;

	@FXML
	private MenuItem miAcercaDe;

	@FXML
	private MenuItem miCerrarSesion;

	@FXML
	private MenuItem miEditarUsuario;

	@FXML
	private MenuItem miEliminarUsuario;

	@FXML
	private MenuItem miNuevoUsuario;

	@FXML
	private MenuItem miSalir;

	@FXML
	private TableView<Empleado> tblUsuarios;

	@FXML
	private TextField txtBuscar;

	@FXML
	void onCerrarSesion(ActionEvent event) {
		sesionService.cerrarSesion();
		stageManager.switchScene(FxmlView.LOGIN);
	}

	@FXML
	void onSalir(ActionEvent event) {
		Platform.exit();
	}

	@Autowired
	private EmpleadoRepository empleadoRepository;

	@Autowired
	private SesionService sesionService;

	@Lazy
	@Autowired
	private StageManager stageManager;

}
