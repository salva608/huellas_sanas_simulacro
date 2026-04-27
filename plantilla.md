# 🏢 Sistema de Gestión - [NOMBRE DEL NEGOCIO]

## ¿Cómo resuelve este sistema los problemas operativos?

| Problema | Solución implementada |
|---|---|
| [PROBLEMA 1 del caso] | [Qué tabla o método lo resuelve y cómo] |
| [PROBLEMA 2 del caso] | [Qué tabla o método lo resuelve y cómo] |
| [PROBLEMA 3 del caso] | [Qué tabla o método lo resuelve y cómo] |

## 🏗️ Arquitectura MVC

    Vista (VistaConsola / VistaPrincipal)
        ↓ llama a
    Controlador ([ENTIDAD]Controller)
        ↓ llama a
    Servicio ([ENTIDAD]Service)
        ↓ llama a
    DAO ([ENTIDAD]DAOImpl)
        ↓ habla con
    Base de Datos (PostgreSQL en Supabase)

Regla principal: La vista NUNCA accede directamente a la base de datos.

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

    -- PEGAR AQUÍ EL SCRIPT SQL DE LAS TABLAS

### Paso 2 - Configurar la conexión

Crear el archivo src/main/resources/db.properties:

    db.url=jdbc:postgresql://TU_HOST:5432/postgres?sslmode=require
    db.user=TU_USUARIO
    db.password=TU_PASSWORD

### Paso 3 - Ejecutar las pruebas

Desde IntelliJ hacer clic derecho en [NOMBRE]Test → Run

### Paso 4 - Ejecutar la aplicación

Abrir Main.java en IntelliJ y presionar el botón Run.

## ✅ Evidencia de pruebas unitarias

Prueba 1 - [NOMBRE DEL TEST]
[Qué verifica este test]
Resultado esperado: [Qué debe pasar]

Prueba 2 - [NOMBRE DEL TEST]
[Qué verifica este test]
Resultado esperado: [Qué debe pasar]

## 🔐 Seguridad implementada

- Las contraseñas de usuarios se encriptan con BCrypt antes de guardarse en la BD
- Las credenciales de conexión están en db.properties excluido con .gitignore
- Las consultas SQL usan PreparedStatement para evitar inyección SQL

## 👤 Autor

Desarrollado por [TU NOMBRE]
[NOMBRE DEL NEGOCIO] - [AÑO]