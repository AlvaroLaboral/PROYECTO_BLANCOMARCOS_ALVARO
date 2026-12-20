package com.alvaro.clinica.view;

import java.util.ResourceBundle;

/**
 * Pantallas de la aplicación. Cada una sabe su título (en Bundle.properties)
 * y la ruta de su FXML.
 */
public enum FxmlView {

	LOGIN {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("login.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/Login.fxml";
		}
	},
	ADMIN {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("admin.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/Admin.fxml";
		}
	},
	SECRETARIADO {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("secretariado.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/Secretariado.fxml";
		}
	},
	ENFERMERIA {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("enfermeria.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/Enfermeria.fxml";
		}
	},
	CIRUGIA {
		@Override
		public String getTitle() {
			return getStringFromResourceBundle("cirugia.title");
		}

		@Override
		public String getFxmlFile() {
			return "/fxml/Cirugia.fxml";
		}
	};

	public abstract String getTitle();

	public abstract String getFxmlFile();

	String getStringFromResourceBundle(String key) {
		return ResourceBundle.getBundle("Bundle").getString(key);
	}
}
