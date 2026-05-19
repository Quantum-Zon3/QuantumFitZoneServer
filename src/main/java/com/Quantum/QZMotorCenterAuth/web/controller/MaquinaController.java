package com.Quantum.QZMotorCenterAuth.web.controller;

import com.Quantum.QZMotorCenterAuth.dominio.servicio.MaquinaService;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.MaquinaDto;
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
@RequestMapping("/QFZServer/maquinas")
@Tag(name = "Maquina", description = "Controlador de máquinas del gimnasio")
@Slf4j
public class MaquinaController {

    private final MaquinaService maquinaService;
    private final Executor asyncExecutor;

    @Autowired
    public MaquinaController(MaquinaService maquinaService, @Qualifier("asyncExecutor") Executor asyncExecutor) {
        this.maquinaService = maquinaService;
        this.asyncExecutor = asyncExecutor;
    }

    @PostMapping
    @Operation(summary = "Crear nueva máquina")
    public CompletableFuture<ResponseEntity<MaquinaDto>> save(@RequestBody MaquinaDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return ResponseEntity.status(HttpStatus.CREATED).body(maquinaService.save(dto));
            } catch (IllegalArgumentException e) {
                return ResponseEntity.<MaquinaDto>badRequest().build();
            }
        }, asyncExecutor);
    }

    @GetMapping
    @Operation(summary = "Listar todas las máquinas")
    public CompletableFuture<ResponseEntity<List<MaquinaDto>>> findAll() {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(maquinaService.findAll()), asyncExecutor);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar máquina por ID")
    public CompletableFuture<ResponseEntity<MaquinaDto>> findById(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(maquinaService.findById(id)); }
            catch (RuntimeException e) { return ResponseEntity.<MaquinaDto>notFound().build(); }
        }, asyncExecutor);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar máquina")
    public CompletableFuture<ResponseEntity<MaquinaDto>> update(@PathVariable Integer id, @RequestBody MaquinaDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try { return ResponseEntity.ok(maquinaService.update(id, dto)); }
            catch (RuntimeException e) { return ResponseEntity.<MaquinaDto>notFound().build(); }
        }, asyncExecutor);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar máquina")
    public CompletableFuture<ResponseEntity<Void>> delete(@PathVariable Integer id) {
        return CompletableFuture.supplyAsync(() -> {
            try { maquinaService.delete(id); return ResponseEntity.<Void>noContent().build(); }
            catch (RuntimeException e) { return ResponseEntity.<Void>notFound().build(); }
        }, asyncExecutor);
    }
}
