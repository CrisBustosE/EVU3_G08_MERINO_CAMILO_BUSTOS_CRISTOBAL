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
