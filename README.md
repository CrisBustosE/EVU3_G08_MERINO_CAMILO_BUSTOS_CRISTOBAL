# Gestión de Prácticas Profesionales

Evaluación Unidad 3 – Desarrollo de Software Web II (IPSS)
Grupo 08: Camilo Meriño · Cristóbal Bustos

## Requisitos

- Java 21 (JDK)
- MySQL 8.4 LTS
- No es necesario instalar Maven: el proyecto incluye Maven Wrapper (`mvnw` / `mvnw.cmd`).

## Ejecución

1. Clonar el repositorio y entrar a la carpeta del proyecto:

   ```bash
   git clone https://github.com/CrisBustosE/EVU3_G08_MERINO_CAMILO_BUSTOS_CRISTOBAL.git
   cd EVU3_G08_MERINO_CAMILO_BUSTOS_CRISTOBAL
   ```

2. Tener MySQL corriendo en `localhost:3306`. La base `gestion_practicas` se crea sola al iniciar. Por defecto se usa el usuario `root` con clave `root`; para usar otros valores, definir las variables de entorno `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USERNAME` y `DB_PASSWORD` antes de levantar la aplicación.

3. Levantar la aplicación **desde la raíz del proyecto** (donde está `pom.xml`):

   | Terminal | Comando |
   |---|---|
   | Git Bash / Linux / macOS | `./mvnw spring-boot:run` |
   | PowerShell / CMD | `.\mvnw.cmd spring-boot:run` |

4. La API queda disponible en `http://localhost:8080` cuando aparece el mensaje `Tomcat started on port 8080`.

5. Para detenerla: `Ctrl + C`.

## Endpoints

Todas las peticiones llevan el header `X-Persona-Id` con el id de la persona (ver "Datos de prueba").

| Método | Ruta | Perfil | Descripción |
|---|---|---|---|
| POST | `/api/practicas` | Estudiante o profesor | Registra una práctica (el profesor envía `estudianteId`) |
| GET | `/api/practicas/mias` | Estudiante | Lista las prácticas propias |
| GET | `/api/practicas/{id}` | Estudiante | Consulta una práctica propia |
| GET | `/api/practicas[?estado=]` | Profesor | Lista todas, con filtro opcional por estado |
| PUT | `/api/practicas/{id}` | Profesor | Actualiza una práctica |
| DELETE | `/api/practicas/{id}` | Profesor | Elimina una práctica (no en estado EN_CURSO) |

Ejemplo de petición a un endpoint
```bash
curl -X POST http://localhost:8080/api/practicas \
  -H "Content-Type: application/json" -H "X-Persona-Id: 1" \
  -d '{"empresaId":2,"fechaInicio":"2027-08-05","fechaTermino":"2027-10-30","horas":320,"descripcion":"Práctica de desarrollo"}'
```

## Pruebas con Postman

Importar en Postman las colecciones de la carpeta `postman/` y ejecutarlas con **Run collection**, con la aplicación levantada y la base recién cargada por `DataLoader`. Las colecciones modifican datos (crean, finalizan y eliminan prácticas), por lo que no son repetibles: para volver a correrlas, borrar la base `gestion_practicas` (`DROP DATABASE gestion_practicas;`) y reiniciar la aplicación. Se recomienda reiniciar la base antes de cada colección.

- `EVU3_Estudiante.postman_collection.json`: perfil estudiante (24 peticiones, 50 pruebas).
- `EVU3_Profesor.postman_collection.json`: perfil profesor (22 peticiones, 48 pruebas).   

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

| Id | Nombre | RUT | Dirección | Teléfono |
|---|---|---|---|---|
| 1 | Tecno Norte SpA | 76123456-0 | Av. del Mar 1250, La Serena | +56512345678 |
| 2 | Electro Coquimbo Ltda. | 77654321-7 | Calle Aldunate 845, Coquimbo | +56518765432 |

### Prácticas

| Id | Estudiante | Empresa | Profesor | Jefe directo | Estado |
|---|---|---|---|---|---|
| 1 | Ana Rojas | Tecno Norte SpA | Carla Muñoz | Marcela Díaz | EN_CURSO |
| 2 | Benjamín Soto | Electro Coquimbo Ltda. | Diego Pérez | Jorge Vega | FINALIZADA |
| 3 | Benjamín Soto | Tecno Norte SpA | (sin asignar) | Marcela Díaz | PENDIENTE |
