package com.Quantum.QZMotorCenterAuth.web.controller;

import com.Quantum.QZMotorCenterAuth.dominio.servicio.RutinaEjercicioService;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.RutinaEjercicioDto;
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
@RequestMapping("/QFZServer/rutina-ejercicios")
@Tag(name = "RutinaEjercicio", description = "Relación entre rutinas y ejercicios del catálogo")
@Slf4j
public class RutinaEjercicioController {

    private final RutinaEjercicioService service;
    private final Executor asyncExecutor;

    @Autowired
    public RutinaEjercicioController(RutinaEjercicioService service, @Qualifier("asyncExecutor") Executor asyncExecutor) {
        this.service = service;
        this.asyncExecutor = asyncExecutor;
    }

    @PostMapping
    @Operation(summary = "Crear relación rutina-ejercicio")
    public CompletableFuture<ResponseEntity<RutinaEjercicioDto>> save(@RequestBody RutinaEjercicioDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto)); }
            catch (IllegalArgumentException e) { return ResponseEntity.<RutinaEjercicioDto>badRequest().build(); }
        }, asyncExecutor);
    }

    @GetMapping
    @Operation(summary = "Listar todas las relaciones")
    public CompletableFuture<ResponseEntity<List<RutinaEjercicioDto>>> findAll() {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(service.findAll()), asyncExecutor);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por ID")
    public CompletableFuture<ResponseEntity<RutinaEjercicioDto>> findById(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(service.findById(id)); }
            catch (RuntimeException e) { return ResponseEntity.<RutinaEjercicioDto>notFound().build(); }
        }, asyncExecutor);
    }

    @GetMapping("/rutina/{idRutina}")
    @Operation(summary = "Buscar ejercicios por rutina")
    public CompletableFuture<ResponseEntity<List<RutinaEjercicioDto>>> findByRutina(@PathVariable Integer idRutina) {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(service.findByIdRutina(idRutina)), asyncExecutor);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar relación")
    public CompletableFuture<ResponseEntity<RutinaEjercicioDto>> update(@PathVariable Integer id, @RequestBody RutinaEjercicioDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(service.update(id, dto)); }
            catch (RuntimeException e) { return ResponseEntity.<RutinaEjercicioDto>notFound().build(); }
        }, asyncExecutor);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar relación")
    public CompletableFuture<ResponseEntity<Void>> delete(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { service.delete(id); return ResponseEntity.<Void>noContent().build(); }
            catch (RuntimeException e) { return ResponseEntity.<Void>notFound().build(); }
        }, asyncExecutor);
    }
}
