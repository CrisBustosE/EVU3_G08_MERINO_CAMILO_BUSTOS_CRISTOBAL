# Gestión Practicas - 

Evaluación Unidad 3 – Desarrollo de Software Web II (IPSS)
Grupo 08: Camilo Meriño · Cristóbal Bustos

## Requisitos

- Java 21 (JDK)
- MySQL 8.4 LTS
- No es necesario instalar Maven: el proyecto incluye Maven Wrapper (`mvnw` / `mvnw.cmd`).

## Ejecución

1. Clonar el repositorio y entrar a la carpeta del proyecto:

   ```bash
   git clone https://github.com/cmerinho/EVU3_G08_MERINO_CAMILO_BUSTOS_CRISTOBAL.git
   cd EVU3_G08_MERINO_CAMILO_BUSTOS_CRISTOBAL
   ```

2. Levantar la aplicación **desde la raíz del proyecto** (donde está `pom.xml`):

   | Terminal | Comando |
   |---|---|
   | Git Bash / Linux / macOS | `./mvnw spring-boot:run` |
   | PowerShell / CMD | `.\mvnw.cmd spring-boot:run` |

3. La API queda disponible en `http://localhost:8080` cuando aparece el mensaje `Tomcat started on port 8080`.

4. Para detenerla: `Ctrl + C`.   

## Datos de prueba

Al iniciar con la base vacía, `DataLoader` carga estos registros. Los ids son válidos en una base nueva: si se borran datos a mano, los ids cambian. Para volver a cargarlos, borrar la base `gestion_practicas` y levantar de nuevo la aplicación.

### Personas (valor del header `X-Persona-Id`)

| Id | Perfil | Nombre | RUT |
|---|---|---|---|
| 1 | Estudiante | Ana Rojas | 11111111-1 |
| 2 | Estudiante | Benjamín Soto | 22222222-2 |
| 3 | Profesor | Carla Muñoz | 12345678-5 |
| 4 | Profesor | Diego Pérez | 9876543-3 |

### Empresas

| Id | Nombre | RUT |
|---|---|---|
| 1 | Tecno Norte SpA | 76123456-0 |
| 2 | Electro Coquimbo Ltda. | 77654321-7 |

### Prácticas

| Id | Estudiante | Empresa | Profesor | Estado |
|---|---|---|---|---|
| 1 | Ana Rojas | Tecno Norte SpA | Carla Muñoz | EN_CURSO |
| 2 | Benjamín Soto | Electro Coquimbo Ltda. | Diego Pérez | FINALIZADA |
| 3 | Benjamín Soto | Tecno Norte SpA | (sin asignar) | PENDIENTE |
