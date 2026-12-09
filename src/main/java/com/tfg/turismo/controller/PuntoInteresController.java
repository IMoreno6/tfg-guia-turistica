package com.tfg.turismo.controller;

import com.tfg.turismo.model.PuntoInteres;
import com.tfg.turismo.service.PuntoInteresService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pois")
@CrossOrigin(origins = "*")
@Tag(name = "Puntos de Interés", description = "Gestión de monumentos y detección por Geofencing")
public class PuntoInteresController {

    private final PuntoInteresService service;

    public PuntoInteresController(PuntoInteresService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar todos los monumentos", description = "Devuelve todos los puntos turísticos registrados")
    public ResponseEntity<List<PuntoInteres>> listarTodos() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    @PostMapping
    @Operation(summary = "Crear nuevo monumento", description = "Añade un nuevo punto de interés con su radio de geofencing")
    public ResponseEntity<PuntoInteres> crear(@RequestBody PuntoInteres poi) {
        return ResponseEntity.ok(service.guardar(poi));
    }

    @GetMapping("/cercanos")
    @Operation(summary = "Detectar monumentos por proximidad", description = "Devuelve los puntos cuyo radio de geofencing cubre la ubicación actual del usuario")
    public ResponseEntity<List<PuntoInteres>> obtenerCercanos(
            @RequestParam double lat,
            @RequestParam double lon,
            @RequestParam(required = false) Double radio) {
        return ResponseEntity.ok(service.buscarCercanos(lat, lon, radio));
    }
}