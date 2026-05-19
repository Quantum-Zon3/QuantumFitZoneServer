package com.Quantum.QZMotorCenterAuth.web.controller;

import com.Quantum.QZMotorCenterAuth.dominio.servicio.HistorialEjercicioService;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.HistorialEjercicioDto;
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
@RequestMapping("/QFZServer/historial-ejercicios")
@Tag(name = "HistorialEjercicio", description = "Detalle de ejercicios en sesiones")
@Slf4j
public class HistorialEjercicioController {

    private final HistorialEjercicioService service;
    private final Executor asyncExecutor;

    @Autowired
    public HistorialEjercicioController(HistorialEjercicioService service, @Qualifier("asyncExecutor") Executor asyncExecutor) {
        this.service = service;
        this.asyncExecutor = asyncExecutor;
    }

    @PostMapping
    @Operation(summary = "Crear historial de ejercicio")
    public CompletableFuture<ResponseEntity<HistorialEjercicioDto>> save(@RequestBody HistorialEjercicioDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto)); }
            catch (IllegalArgumentException e) { return ResponseEntity.<HistorialEjercicioDto>badRequest().build(); }
        }, asyncExecutor);
    }

    @GetMapping
    @Operation(summary = "Listar todos")
    public CompletableFuture<ResponseEntity<List<HistorialEjercicioDto>>> findAll() {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(service.findAll()), asyncExecutor);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por ID")
    public CompletableFuture<ResponseEntity<HistorialEjercicioDto>> findById(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(service.findById(id)); }
            catch (RuntimeException e) { return ResponseEntity.<HistorialEjercicioDto>notFound().build(); }
        }, asyncExecutor);
    }

    @GetMapping("/historial/{idHistorial}")
    @Operation(summary = "Buscar por historial de entrenamiento")
    public CompletableFuture<ResponseEntity<List<HistorialEjercicioDto>>> findByHistorial(@PathVariable Integer idHistorial) {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(service.findByIdHistorial(idHistorial)), asyncExecutor);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar")
    public CompletableFuture<ResponseEntity<HistorialEjercicioDto>> update(@PathVariable Integer id, @RequestBody HistorialEjercicioDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(service.update(id, dto)); }
            catch (RuntimeException e) { return ResponseEntity.<HistorialEjercicioDto>notFound().build(); }
        }, asyncExecutor);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar")
    public CompletableFuture<ResponseEntity<Void>> delete(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { service.delete(id); return ResponseEntity.<Void>noContent().build(); }
            catch (RuntimeException e) { return ResponseEntity.<Void>notFound().build(); }
        }, asyncExecutor);
    }
}
