package com.Quantum.QZMotorCenterAuth.web.controller;

import com.Quantum.QZMotorCenterAuth.dominio.servicio.SerieService;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.SerieDto;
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
@RequestMapping("/QFZServer/series")
@Tag(name = "Serie", description = "Controlador de series individuales")
@Slf4j
public class SerieController {

    private final SerieService serieService;
    private final Executor asyncExecutor;

    @Autowired
    public SerieController(SerieService serieService, @Qualifier("asyncExecutor") Executor asyncExecutor) {
        this.serieService = serieService;
        this.asyncExecutor = asyncExecutor;
    }

    @PostMapping
    @Operation(summary = "Crear nueva serie")
    public CompletableFuture<ResponseEntity<SerieDto>> save(@RequestBody SerieDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.status(HttpStatus.CREATED).body(serieService.save(dto)); }
            catch (IllegalArgumentException e) { return ResponseEntity.<SerieDto>badRequest().build(); }
        }, asyncExecutor);
    }

    @GetMapping
    @Operation(summary = "Listar todas las series")
    public CompletableFuture<ResponseEntity<List<SerieDto>>> findAll() {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(serieService.findAll()), asyncExecutor);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar serie por ID")
    public CompletableFuture<ResponseEntity<SerieDto>> findById(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(serieService.findById(id)); }
            catch (RuntimeException e) { return ResponseEntity.<SerieDto>notFound().build(); }
        }, asyncExecutor);
    }

    @GetMapping("/ejercicio/{idEjercicio}")
    @Operation(summary = "Buscar series por ejercicio")
    public CompletableFuture<ResponseEntity<List<SerieDto>>> findByEjercicio(@PathVariable Integer idEjercicio) {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(serieService.findByIdEjercicio(idEjercicio)), asyncExecutor);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar serie")
    public CompletableFuture<ResponseEntity<SerieDto>> update(@PathVariable Integer id, @RequestBody SerieDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(serieService.update(id, dto)); }
            catch (RuntimeException e) { return ResponseEntity.<SerieDto>notFound().build(); }
        }, asyncExecutor);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar serie")
    public CompletableFuture<ResponseEntity<Void>> delete(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { serieService.delete(id); return ResponseEntity.<Void>noContent().build(); }
            catch (RuntimeException e) { return ResponseEntity.<Void>notFound().build(); }
        }, asyncExecutor);
    }
}
