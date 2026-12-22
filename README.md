# Clínica La Laboral

Proyecto Intermodular de 2º DAM (CIFP La Laboral, curso 2026-2027).

Aplicación de escritorio para la gestión de una clínica: pacientes, historiales, tratamientos, citas, personal y alergias. Está desarrollada con **Spring Boot**, **JPA** y **JavaFX**, siguiendo el patrón **Modelo-Vista-Controlador**.

**Autor:** Álvaro Blanco Marcos

---

## Estado del proyecto

**Versión 2.0 (Hito 2):**

- Proyecto Spring Boot + JPA + JavaFX con las entidades del diagrama de clases.
- Inicio de sesión con usuario y contraseña, con mensaje de error si las credenciales no son correctas.
- Redirección a la pantalla propia de cada perfil: Administrador, Secretariado, Enfermería y Cirugía.
- Cierre de sesión desde cualquier pantalla, que vuelve al inicio de sesión.
- Script de creación de la base de datos con usuarios de prueba.

---

## Tecnologías

| Tecnología | Versión |
|---|---|
| Java (JDK) | 25 |
| Maven | 3.9 o superior |
| Spring Boot | 3.5.7 |
| Spring Data JPA / Hibernate | 6.6 |
| JavaFX | 25 |
| MySQL Connector/J | 9.4 |
| Base de datos | MySQL 8 o MariaDB 11.4 (XAMPP) |

---

## Estructura del proyecto

```
PROYECTO_BLANCOMARCOS_ALVARO/
├── docu/                          Documentación del proyecto (Word y PDF)
├── src/main/java/com/alvaro/clinica/
│   ├── ClinicaApplication.java    Clase principal: arranca Spring y JavaFX
│   ├── config/                    Integración Spring-JavaFX (StageManager, SpringFXMLLoader...)
│   ├── controller/                Controladores de las pantallas
│   ├── modelo/                    Entidades JPA
│   ├── repository/                Repositorios de Spring Data JPA
│   ├── service/                   Lógica de negocio (sesión de usuario)
│   └── view/                      Enumerado FxmlView con las vistas
└── src/main/resources/
    ├── fxml/                      Pantallas (Login, Admin, Secretariado, Enfermeria, Cirugia)
    ├── application.properties     Configuración de la conexión a la base de datos
    ├── Bundle.properties          Títulos de las ventanas
    └── clinicaspring_alvaroblanco.sql   Script de creación de la base de datos
```

---

## Instalación y ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/AlvaroLaboral/PROYECTO_BLANCOMARCOS_ALVARO.git
```

### 2. Crear la base de datos

1. Arrancar MySQL o MariaDB (por ejemplo, desde el panel de XAMPP).
2. Abrir phpMyAdmin (o MySQL Workbench) e importar el script `src/main/resources/clinicaspring_alvaroblanco.sql`.

El script crea la base de datos `clinicaspring_alvaroblanco`, sus 13 tablas y los usuarios de prueba. Se puede ejecutar varias veces: borra las tablas y las vuelve a crear.

### 3. Revisar la conexión

En `src/main/resources/application.properties` están los datos de conexión. Por defecto usa el usuario `root` sin contraseña, que es la configuración de XAMPP:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/clinicaspring_alvaroblanco?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=
```

Si tu usuario `root` tiene contraseña, ponla en `spring.datasource.password`.

### 4. Ejecutar la aplicación

Desde la carpeta del proyecto:

```bash
mvn clean javafx:run
```

Desde Eclipse: clic derecho en el proyecto → **Run As → Maven build...** → en *Goals* escribir `clean javafx:run`.

---

## Usuarios de prueba

| Perfil | Usuario | Contraseña |
|---|---|---|
| Administrador | `admin` | `admin` |
| Secretariado | `camila` | `cam1las` |
| Enfermería | `patrigc` | `patri` |
| Cirugía | `alberto` | `alberto` |

Las credenciales del administrador se cargan desde `application.properties`. El resto de usuarios están en la tabla `empleado` de la base de datos.

---

## Nota sobre MariaDB

El proyecto se ha desarrollado con MariaDB (XAMPP), que es compatible con MySQL. Para que Hibernate funcione con el conector de MySQL sobre MariaDB, `application.properties` incluye estas líneas:

```properties
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.properties.hibernate.boot.allow_jdbc_metadata_access=false
spring.jpa.properties.hibernate.default_catalog=clinicaspring_alvaroblanco
```

Con MySQL no son necesarias, pero tampoco afectan a su funcionamiento.

---

## Documentación

La documentación del proyecto está en la carpeta `docu/`: requisitos, casos de uso, diagramas E/R, relacional y de clases, mapa de navegabilidad, tecnologías y planificación.
