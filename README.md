# 🐾 Clínica Veterinaria Huellas Sanas

## ¿Cómo resuelve este sistema los problemas operativos?

| Problema | Solución implementada |
|---|---|
| Pérdida del historial médico | Se creó la tabla `historial_medico` en PostgreSQL vinculada a cada mascota. Guarda fecha, diagnóstico y tratamiento de cada consulta |
| Conflictos de agenda | El método `existeConflicto()` en `CitaDAOImpl` consulta la BD antes de agendar. Si el veterinario ya tiene cita a esa hora, el sistema lo rechaza automáticamente |
| Información desconectada | Se usó una base de datos relacional con llaves foráneas. Cliente → Mascota → Cita están conectados. Si cambia el teléfono del dueño, se actualiza en un solo lugar |

## 🏗️ Arquitectura MVC

    Vista (VistaConsola / VistaPrincipal)
        ↓ llama a
    Controlador (CitaController)
        ↓ llama a
    Servicio (CitaService)
        ↓ llama a
    DAO (MascotaDAOImpl / CitaDAOImpl / HistorialDAOImpl)
        ↓ habla con
    Base de Datos (PostgreSQL en Supabase)

Regla principal: La vista NUNCA accede directamente a la base de datos.
El controlador es el único punto de entrada desde la vista hacia la lógica de negocio.

## 🛠️ Tecnologías usadas

- Java 21
- Maven como gestor de dependencias
- PostgreSQL alojado en Supabase
- JDBC nativo para conexión a la BD
- BCrypt para encriptación de contraseñas
- JUnit 5 para pruebas unitarias
- Swing para interfaz gráfica de escritorio

## ⚙️ Instrucciones para ejecutar

### Paso 1 - Crear las tablas en Supabase

Ir a Supabase → SQL Editor y ejecutar:

    CREATE TABLE usuario (
        id SERIAL PRIMARY KEY,
        nombre VARCHAR(100) NOT NULL,
        email VARCHAR(100) UNIQUE NOT NULL,
        password_hash VARCHAR(255) NOT NULL,
        rol VARCHAR(20) NOT NULL
    );
    CREATE TABLE cliente (
        id INTEGER PRIMARY KEY REFERENCES usuario(id),
        telefono VARCHAR(20),
        direccion VARCHAR(200)
    );
    CREATE TABLE veterinario (
        id INTEGER PRIMARY KEY REFERENCES usuario(id),
        especialidad VARCHAR(100),
        licencia VARCHAR(50)
    );
    CREATE TABLE mascota (
        id SERIAL PRIMARY KEY,
        nombre VARCHAR(100) NOT NULL,
        especie VARCHAR(50),
        raza VARCHAR(50),
        cliente_id INTEGER REFERENCES cliente(id)
    );
    CREATE TABLE cita (
        id SERIAL PRIMARY KEY,
        fecha_hora TIMESTAMP NOT NULL,
        motivo VARCHAR(200),
        estado VARCHAR(20),
        mascota_id INTEGER REFERENCES mascota(id),
        veterinario_id INTEGER REFERENCES veterinario(id)
    );
    CREATE TABLE historial_medico (
        id SERIAL PRIMARY KEY,
        fecha DATE NOT NULL,
        diagnostico TEXT,
        tratamiento TEXT,
        mascota_id INTEGER REFERENCES mascota(id)
    );

### Paso 2 - Configurar la conexión

Crear el archivo src/main/resources/db.properties con los datos de Supabase:

    db.url=jdbc:postgresql://TU_HOST:5432/postgres?sslmode=require
    db.user=TU_USUARIO
    db.password=TU_PASSWORD

Este archivo está en .gitignore y nunca se sube a GitHub por seguridad.

### Paso 3 - Ejecutar las pruebas

Desde IntelliJ hacer clic derecho en CitaServiceTest → Run

O desde terminal:

    mvn test

### Paso 4 - Ejecutar la aplicación

Abrir Main.java en IntelliJ y presionar el botón Run.
Se abre la ventana gráfica de Swing automáticamente.

## ✅ Evidencia de pruebas unitarias

Prueba 1 - testValidarHorarioDisponible
Verifica que un veterinario con ID 999 no tiene conflicto en el año 2030.
Resultado esperado: true (horario disponible)

Prueba 2 - testRegistrarMascotaYCita
Verifica que la transacción JDBC registra una mascota y su primera cita sin errores.
Resultado esperado: no lanza ninguna excepción

## 🔐 Seguridad implementada

- Las contraseñas de usuarios se encriptan con BCrypt antes de guardarse en la BD
- Las credenciales de conexión están en db.properties que está excluido del repositorio con .gitignore
- Las consultas SQL usan PreparedStatement para evitar inyección SQL

## 👤 Autor

Desarrollado por Randolph
Clínica Veterinaria Huellas Sanas - 2024