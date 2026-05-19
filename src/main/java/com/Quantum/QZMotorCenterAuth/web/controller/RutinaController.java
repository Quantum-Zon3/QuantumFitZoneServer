package com.Quantum.QZMotorCenterAuth.web.controller;

import com.Quantum.QZMotorCenterAuth.dominio.servicio.RutinaService;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.RutinaDto;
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
@RequestMapping("/QFZServer/rutinas")
@Tag(name = "Rutina", description = "Controlador de rutinas de entrenamiento")
@Slf4j
public class RutinaController {

    private final RutinaService rutinaService;
    private final Executor asyncExecutor;

    @Autowired
    public RutinaController(RutinaService rutinaService, @Qualifier("asyncExecutor") Executor asyncExecutor) {
        this.rutinaService = rutinaService;
        this.asyncExecutor = asyncExecutor;
    }

    @PostMapping
    @Operation(summary = "Crear nueva rutina")
    public CompletableFuture<ResponseEntity<RutinaDto>> save(@RequestBody RutinaDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.status(HttpStatus.CREATED).body(rutinaService.save(dto)); }
            catch (IllegalArgumentException e) { return ResponseEntity.<RutinaDto>badRequest().build(); }
        }, asyncExecutor);
    }

    @GetMapping
    @Operation(summary = "Listar todas las rutinas")
    public CompletableFuture<ResponseEntity<List<RutinaDto>>> findAll() {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(rutinaService.findAll()), asyncExecutor);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar rutina por ID")
    public CompletableFuture<ResponseEntity<RutinaDto>> findById(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(rutinaService.findById(id)); }
            catch (RuntimeException e) { return ResponseEntity.<RutinaDto>notFound().build(); }
        }, asyncExecutor);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar rutina")
    public CompletableFuture<ResponseEntity<RutinaDto>> update(@PathVariable Integer id, @RequestBody RutinaDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(rutinaService.update(id, dto)); }
            catch (RuntimeException e) { return ResponseEntity.<RutinaDto>notFound().build(); }
        }, asyncExecutor);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar rutina")
    public CompletableFuture<ResponseEntity<Void>> delete(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { rutinaService.delete(id); return ResponseEntity.<Void>noContent().build(); }
            catch (RuntimeException e) { return ResponseEntity.<Void>notFound().build(); }
        }, asyncExecutor);
    }
}
