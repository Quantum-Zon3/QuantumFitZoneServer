package com.Quantum.QZMotorCenterAuth.web.controller;

import com.Quantum.QZMotorCenterAuth.dominio.servicio.ExerciseCatalogService;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.ExerciseCatalogDto;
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
@RequestMapping("/QFZServer/exercise-catalog")
@Tag(name = "ExerciseCatalog", description = "Catálogo de ejercicios")
@Slf4j
public class ExerciseCatalogController {

    private final ExerciseCatalogService service;
    private final Executor asyncExecutor;

    @Autowired
    public ExerciseCatalogController(ExerciseCatalogService service, @Qualifier("asyncExecutor") Executor asyncExecutor) {
        this.service = service;
        this.asyncExecutor = asyncExecutor;
    }

    @PostMapping
    @Operation(summary = "Crear ejercicio en catálogo")
    public CompletableFuture<ResponseEntity<ExerciseCatalogDto>> save(@RequestBody ExerciseCatalogDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto)); }
            catch (IllegalArgumentException e) { return ResponseEntity.<ExerciseCatalogDto>badRequest().build(); }
        }, asyncExecutor);
    }

    @GetMapping
    @Operation(summary = "Listar todos los ejercicios del catálogo")
    public CompletableFuture<ResponseEntity<List<ExerciseCatalogDto>>> findAll() {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(service.findAll()), asyncExecutor);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar ejercicio por ID")
    public CompletableFuture<ResponseEntity<ExerciseCatalogDto>> findById(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(service.findById(id)); }
            catch (RuntimeException e) { return ResponseEntity.<ExerciseCatalogDto>notFound().build(); }
        }, asyncExecutor);
    }

    @GetMapping("/grupo/{grupoMuscular}")
    @Operation(summary = "Buscar ejercicios por grupo muscular")
    public CompletableFuture<ResponseEntity<List<ExerciseCatalogDto>>> findByGrupo(@PathVariable String grupoMuscular) {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(service.findByGrupoMuscular(grupoMuscular)), asyncExecutor);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar ejercicio del catálogo")
    public CompletableFuture<ResponseEntity<ExerciseCatalogDto>> update(@PathVariable Integer id, @RequestBody ExerciseCatalogDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(service.update(id, dto)); }
            catch (RuntimeException e) { return ResponseEntity.<ExerciseCatalogDto>notFound().build(); }
        }, asyncExecutor);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar ejercicio del catálogo")
    public CompletableFuture<ResponseEntity<Void>> delete(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { service.delete(id); return ResponseEntity.<Void>noContent().build(); }
            catch (RuntimeException e) { return ResponseEntity.<Void>notFound().build(); }
        }, asyncExecutor);
    }
}
