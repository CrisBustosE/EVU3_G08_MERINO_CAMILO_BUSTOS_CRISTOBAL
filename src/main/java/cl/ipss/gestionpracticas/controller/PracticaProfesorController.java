package cl.ipss.gestionpracticas.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import cl.ipss.gestionpracticas.dto.PracticaActualizarRequest;
import cl.ipss.gestionpracticas.dto.PracticaResponse;
import cl.ipss.gestionpracticas.model.EstadoPractica;
import cl.ipss.gestionpracticas.service.PracticaProfesorService;
import jakarta.validation.Valid;

/**
 * Endpoints de prácticas exclusivos del perfil profesor.
 * El controller solo recibe la petición y responde: la lógica está en PracticaProfesorService.
 * El header X-Persona-Id es opcional aquí para que, si falta, PermisoService
 * responda 400 con un mensaje claro.
 */
@RestController
@RequestMapping("/api/practicas")
public class PracticaProfesorController {

    private final PracticaProfesorService practicaProfesorService;

    public PracticaProfesorController(PracticaProfesorService practicaProfesorService) {
        this.practicaProfesorService = practicaProfesorService;
    }

    /** GET /api/practicas  (filtro opcional: ?estado=EN_CURSO) */
    @GetMapping
    public ResponseEntity<List<PracticaResponse>> listar(
            @RequestHeader(name = "X-Persona-Id", required = false) Long personaId,
            @RequestParam(name = "estado", required = false) EstadoPractica estado) {
        return ResponseEntity.ok(practicaProfesorService.listar(personaId, estado));
    }

    /** PUT /api/practicas/{id}: responde 200 con la práctica actualizada. */
    @PutMapping("/{id}")
    public ResponseEntity<PracticaResponse> actualizar(
            @RequestHeader(name = "X-Persona-Id", required = false) Long personaId,
            @PathVariable("id") Long id,
            @Valid @RequestBody PracticaActualizarRequest datos) {
        return ResponseEntity.ok(practicaProfesorService.actualizar(personaId, id, datos));
    }

    /** DELETE /api/practicas/{id}: responde 204 (sin contenido) si se eliminó. */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @RequestHeader(name = "X-Persona-Id", required = false) Long personaId,
            @PathVariable("id") Long id) {
        practicaProfesorService.eliminar(personaId, id);
        return ResponseEntity.noContent().build();
    }
}
