package com.Quantum.QZMotorCenterAuth.web.controller;

import com.Quantum.QZMotorCenterAuth.dominio.servicio.EjercicioService;
import com.Quantum.QZMotorCenterAuth.dominio.servicio.SerieService;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.EjercicioDto;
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
@RequestMapping("/QFZServer/ejercicios")
@Tag(name = "Ejercicio", description = "Controlador de ejercicios asignados a rutinas")
@Slf4j
public class EjercicioController {

    private final EjercicioService ejercicioService;
    private final SerieService serieService;
    private final Executor asyncExecutor;

    @Autowired
    public EjercicioController(EjercicioService ejercicioService, SerieService serieService,
                               @Qualifier("asyncExecutor") Executor asyncExecutor) {
        this.ejercicioService = ejercicioService;
        this.serieService = serieService;
        this.asyncExecutor = asyncExecutor;
    }

    @PostMapping
    @Operation(summary = "Crear ejercicio (con series opcionales)")
    public CompletableFuture<ResponseEntity<EjercicioDto>> save(@RequestBody EjercicioDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.status(HttpStatus.CREATED).body(ejercicioService.save(dto)); }
            catch (IllegalArgumentException e) { return ResponseEntity.<EjercicioDto>badRequest().build(); }
        }, asyncExecutor);
    }

    @GetMapping
    @Operation(summary = "Listar todos los ejercicios")
    public CompletableFuture<ResponseEntity<List<EjercicioDto>>> findAll() {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(ejercicioService.findAll()), asyncExecutor);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar ejercicio por ID (incluye series)")
    public CompletableFuture<ResponseEntity<EjercicioDto>> findById(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(ejercicioService.findById(id)); }
            catch (RuntimeException e) { return ResponseEntity.<EjercicioDto>notFound().build(); }
        }, asyncExecutor);
    }

    @GetMapping("/rutina/{idRutina}")
    @Operation(summary = "Buscar ejercicios por rutina")
    public CompletableFuture<ResponseEntity<List<EjercicioDto>>> findByRutina(@PathVariable Integer idRutina) {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(ejercicioService.findByIdRutina(idRutina)), asyncExecutor);
    }

    @GetMapping("/{id}/series")
    @Operation(summary = "Obtener series de un ejercicio")
    public CompletableFuture<ResponseEntity<List<SerieDto>>> getSeries(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(serieService.findByIdEjercicio(id)), asyncExecutor);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar ejercicio")
    public CompletableFuture<ResponseEntity<EjercicioDto>> update(@PathVariable Integer id, @RequestBody EjercicioDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(ejercicioService.update(id, dto)); }
            catch (RuntimeException e) { return ResponseEntity.<EjercicioDto>notFound().build(); }
        }, asyncExecutor);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar ejercicio")
    public CompletableFuture<ResponseEntity<Void>> delete(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { ejercicioService.delete(id); return ResponseEntity.<Void>noContent().build(); }
            catch (RuntimeException e) { return ResponseEntity.<Void>notFound().build(); }
        }, asyncExecutor);
    }
}
