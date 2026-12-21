-- =====================================================
-- Clínica La Laboral - Hito 2
-- Crea la base de datos, las tablas y datos de prueba
-- =====================================================

DROP DATABASE IF EXISTS clinicaspring_alvaroblanco;
CREATE DATABASE clinicaspring_alvaroblanco CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE clinicaspring_alvaroblanco;

-- ---------------- Empleados (herencia JOINED) ----------------

CREATE TABLE empleado (
    perfil      VARCHAR(31)  NOT NULL,
    idEmpleado  BIGINT       NOT NULL AUTO_INCREMENT,
    apellido1   VARCHAR(50)  NOT NULL,
    apellido2   VARCHAR(50),
    direccion   VARCHAR(150),
    email       VARCHAR(100),
    nifNie      VARCHAR(9)   NOT NULL,
    nombre      VARCHAR(50)  NOT NULL,
    password    VARCHAR(30)  NOT NULL,
    telefono    VARCHAR(15),
    usuario     VARCHAR(30)  NOT NULL,
    PRIMARY KEY (idEmpleado),
    CONSTRAINT uk_empleado_nif UNIQUE (nifNie),
    CONSTRAINT uk_empleado_usuario UNIQUE (usuario)
) ENGINE=InnoDB;

CREATE TABLE secretario (
    aniosExperiencia INTEGER NOT NULL,
    idEmpleado       BIGINT  NOT NULL,
    PRIMARY KEY (idEmpleado),
    CONSTRAINT fk_secretario_empleado FOREIGN KEY (idEmpleado) REFERENCES empleado (idEmpleado)
) ENGINE=InnoDB;

CREATE TABLE enfermero (
    categoria  ENUM('A','B','C') NOT NULL,
    idEmpleado BIGINT            NOT NULL,
    PRIMARY KEY (idEmpleado),
    CONSTRAINT fk_enfermero_empleado FOREIGN KEY (idEmpleado) REFERENCES empleado (idEmpleado)
) ENGINE=InnoDB;

CREATE TABLE cirujano (
    idEmpleado BIGINT NOT NULL,
    PRIMARY KEY (idEmpleado),
    CONSTRAINT fk_cirujano_empleado FOREIGN KEY (idEmpleado) REFERENCES empleado (idEmpleado)
) ENGINE=InnoDB;

-- idEspecialidad es el id del enum Especialidad (no hay tabla)
CREATE TABLE cirujano_especialidad (
    idEmpleado     BIGINT NOT NULL,
    idEspecialidad BIGINT,
    CONSTRAINT fk_cirujano_especialidad_cirujano FOREIGN KEY (idEmpleado) REFERENCES cirujano (idEmpleado)
) ENGINE=InnoDB;

-- ---------------- Pacientes ----------------

CREATE TABLE historial (
    numHistoria BIGINT       NOT NULL AUTO_INCREMENT,
    descripcion VARCHAR(255),
    PRIMARY KEY (numHistoria)
) ENGINE=InnoDB;

-- idAlergia es el id de una alergia guardada en fichero (no hay tabla)
CREATE TABLE historial_alergia (
    numHistoria BIGINT NOT NULL,
    idAlergia   BIGINT,
    CONSTRAINT fk_historial_alergia_historial FOREIGN KEY (numHistoria) REFERENCES historial (numHistoria)
) ENGINE=InnoDB;

CREATE TABLE paciente (
    idPaciente      BIGINT       NOT NULL AUTO_INCREMENT,
    apellido1       VARCHAR(50)  NOT NULL,
    apellido2       VARCHAR(50),
    direccion       VARCHAR(150),
    email           VARCHAR(100),
    fechaNacimiento DATE         NOT NULL,
    nifNie          VARCHAR(9)   NOT NULL,
    nombre          VARCHAR(50)  NOT NULL,
    password        VARCHAR(30),
    telefono        VARCHAR(15),
    usuario         VARCHAR(30),
    numHistoria     BIGINT       NOT NULL,
    PRIMARY KEY (idPaciente),
    CONSTRAINT uk_paciente_nif UNIQUE (nifNie),
    CONSTRAINT uk_paciente_usuario UNIQUE (usuario),
    CONSTRAINT uk_paciente_historial UNIQUE (numHistoria),
    CONSTRAINT fk_paciente_historial FOREIGN KEY (numHistoria) REFERENCES historial (numHistoria)
) ENGINE=InnoDB;

CREATE TABLE tratamiento (
    idTratamiento   BIGINT       NOT NULL AUTO_INCREMENT,
    consentimiento  BIT          NOT NULL,
    fechaInicio     DATE         NOT NULL,
    nombre          VARCHAR(100) NOT NULL,
    idPaciente      BIGINT       NOT NULL,
    PRIMARY KEY (idTratamiento),
    CONSTRAINT fk_tratamiento_paciente FOREIGN KEY (idPaciente) REFERENCES paciente (idPaciente)
) ENGINE=InnoDB;

-- ---------------- Citas (herencia JOINED) ----------------

CREATE TABLE cita (
    tipo          VARCHAR(31) NOT NULL,
    idCita        BIGINT      NOT NULL AUTO_INCREMENT,
    anotacion     TEXT        NOT NULL,
    fechaHora     DATETIME(6) NOT NULL,
    idEmpleado    BIGINT      NOT NULL,
    idTratamiento BIGINT      NOT NULL,
    PRIMARY KEY (idCita),
    CONSTRAINT fk_cita_enfermero FOREIGN KEY (idEmpleado) REFERENCES enfermero (idEmpleado),
    CONSTRAINT fk_cita_tratamiento FOREIGN KEY (idTratamiento) REFERENCES tratamiento (idTratamiento)
) ENGINE=InnoDB;

CREATE TABLE revision (
    idCita BIGINT NOT NULL,
    PRIMARY KEY (idCita),
    CONSTRAINT fk_revision_cita FOREIGN KEY (idCita) REFERENCES cita (idCita)
) ENGINE=InnoDB;

CREATE TABLE intervencion (
    duracionMin INTEGER NOT NULL,
    idCita      BIGINT  NOT NULL,
    PRIMARY KEY (idCita),
    CONSTRAINT fk_intervencion_cita FOREIGN KEY (idCita) REFERENCES cita (idCita)
) ENGINE=InnoDB;

CREATE TABLE intervencion_cirujano (
    idCita     BIGINT NOT NULL,
    idEmpleado BIGINT NOT NULL,
    PRIMARY KEY (idCita, idEmpleado),
    CONSTRAINT fk_intervencion_cirujano_intervencion FOREIGN KEY (idCita) REFERENCES intervencion (idCita),
    CONSTRAINT fk_intervencion_cirujano_cirujano FOREIGN KEY (idEmpleado) REFERENCES cirujano (idEmpleado)
) ENGINE=InnoDB;

-- =====================================================
-- Datos de prueba
-- El administrador (admin / admin) está en application.properties
-- =====================================================

INSERT INTO empleado (idEmpleado, perfil, nombre, apellido1, apellido2, telefono, email, nifNie, direccion, usuario, password) VALUES
(1, 'SECRETARIADO', 'Camila',   'López',    'García',   '600111222', 'camila@clinicalaboral.es',  '12345678Z', 'C/ Uría 10, Oviedo',         'camila',  'cam1las'),
(2, 'ENFERMERIA',   'Patricia', 'González', 'Castro',   '600333444', 'patricia@clinicalaboral.es', '23456789D', 'Av. de la Costa 5, Gijón',   'patrigc', 'patri'),
(3, 'CIRUGIA',      'Alberto',  'Fernández','Suárez',   '600555666', 'alberto@clinicalaboral.es',  '34567890V', 'C/ Corrida 20, Gijón',       'alberto', 'alberto');

INSERT INTO secretario (idEmpleado, aniosExperiencia) VALUES (1, 5);
INSERT INTO enfermero  (idEmpleado, categoria)        VALUES (2, 'A');
INSERT INTO cirujano   (idEmpleado)                   VALUES (3);

-- Alberto: Cirugía plástica (4) y Digestivo (5)
INSERT INTO cirujano_especialidad (idEmpleado, idEspecialidad) VALUES (3, 4), (3, 5);

INSERT INTO historial (numHistoria, descripcion) VALUES (1, 'Sin antecedentes relevantes');

INSERT INTO paciente (idPaciente, nombre, apellido1, apellido2, fechaNacimiento, telefono, email, direccion, nifNie, usuario, password, numHistoria) VALUES
(1, 'Lucía', 'Martínez', 'Rodríguez', '1990-04-15', '600777888', 'lucia@correo.es', 'C/ Mayor 3, Avilés', '45678901G', 'lucia', 'lucia', 1);
