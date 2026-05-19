package com.Quantum.QZMotorCenterAuth.web.controller;

import com.Quantum.QZMotorCenterAuth.dominio.servicio.HistorialEntrenamientoService;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.HistorialEntrenamientoDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@RestController
@RequestMapping("/QFZServer/historial-entrenamientos")
@Tag(name = "HistorialEntrenamiento", description = "Historial de sesiones de entrenamiento")
@Slf4j
public class HistorialEntrenamientoController {

    private final HistorialEntrenamientoService service;
    private final Executor asyncExecutor;

    @Autowired
    public HistorialEntrenamientoController(HistorialEntrenamientoService service, @Qualifier("asyncExecutor") Executor asyncExecutor) {
        this.service = service;
        this.asyncExecutor = asyncExecutor;
    }

    @PostMapping
    @Operation(summary = "Crear historial de entrenamiento")
    public CompletableFuture<ResponseEntity<HistorialEntrenamientoDto>> save(@RequestBody HistorialEntrenamientoDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto)); }
            catch (IllegalArgumentException e) { return ResponseEntity.<HistorialEntrenamientoDto>badRequest().build(); }
        }, asyncExecutor);
    }

    @GetMapping
    @Operation(summary = "Listar todos los historiales")
    public CompletableFuture<ResponseEntity<List<HistorialEntrenamientoDto>>> findAll() {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(service.findAll()), asyncExecutor);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar historial por ID")
    public CompletableFuture<ResponseEntity<HistorialEntrenamientoDto>> findById(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(service.findById(id)); }
            catch (RuntimeException e) { return ResponseEntity.<HistorialEntrenamientoDto>notFound().build(); }
        }, asyncExecutor);
    }

    @GetMapping("/usuario/{correo}")
    @Operation(summary = "Buscar historiales por usuario")
    public CompletableFuture<ResponseEntity<List<HistorialEntrenamientoDto>>> findByUsuario(@PathVariable String correo) {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(service.findByCorreoUsuario(correo)), asyncExecutor);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar historial")
    public CompletableFuture<ResponseEntity<HistorialEntrenamientoDto>> update(@PathVariable Integer id, @RequestBody HistorialEntrenamientoDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(service.update(id, dto)); }
            catch (RuntimeException e) { return ResponseEntity.<HistorialEntrenamientoDto>notFound().build(); }
        }, asyncExecutor);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar historial")
    public CompletableFuture<ResponseEntity<Void>> delete(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { service.delete(id); return ResponseEntity.<Void>noContent().build(); }
            catch (RuntimeException e) { return ResponseEntity.<Void>notFound().build(); }
        }, asyncExecutor);
    }
}
