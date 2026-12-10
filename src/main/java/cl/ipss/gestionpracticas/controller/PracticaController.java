package cl.ipss.gestionpracticas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.ipss.gestionpracticas.dto.PracticaRequest;
import cl.ipss.gestionpracticas.dto.PracticaResponse;
import cl.ipss.gestionpracticas.service.PracticaService;
import jakarta.validation.Valid;

/**
 * Endpoints de prácticas para el perfil estudiante.
 * El perfil se identifica con el header X-Persona-Id (sin login); cada método delega
 * en PracticaService, que valida permisos y reglas de negocio.
 */
@RestController
@RequestMapping("/api/practicas")
public class PracticaController {

    private final PracticaService practicaService;

    public PracticaController(PracticaService practicaService) {
        this.practicaService = practicaService;
    }

    /** GET /api/practicas/mias: lista las prácticas del estudiante que hace la petición. */
    @GetMapping("/mias")
    public ResponseEntity<List<PracticaResponse>> listarPracticasEstudiante(
            @RequestHeader(value = "X-Persona-Id", required = false) Long personaId) {
        return ResponseEntity.ok(practicaService.listarPorEstudiante(personaId));
    }

    /** GET /{practicaId}: devuelve una práctica, solo si pertenece al estudiante que la consulta. */
    @GetMapping("/{practicaId}")
    public ResponseEntity<PracticaResponse> buscarPropia(
            @RequestHeader(value = "X-Persona-Id", required = false) Long personaId,
            @PathVariable Long practicaId) {
        return ResponseEntity.ok(practicaService.obtenerPorIdEstudiante(personaId, practicaId));
    }

    /** POST /api/practicas: valida el cuerpo, registra la práctica y responde 201. */
    @PostMapping
    public ResponseEntity<PracticaResponse> crearPractica(
            @RequestHeader(value = "X-Persona-Id", required = false) Long personaId,
            @Valid @RequestBody PracticaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(practicaService.crear(personaId, request));
    }

}
