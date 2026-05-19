package com.Quantum.QZMotorCenterAuth.web.controller;

import com.Quantum.QZMotorCenterAuth.config.security.JwtService;
import com.Quantum.QZMotorCenterAuth.dominio.servicio.PersonaService;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.LoginRequest;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.RefreshTokenRequest;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.AuthResponse;
import com.Quantum.QZMotorCenterAuth.persistnecia.dto.PersonaDto;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.Token;
import com.Quantum.QZMotorCenterAuth.persistnecia.entidad.TokenType;
import com.Quantum.QZMotorCenterAuth.persistnecia.repositorio.TokenRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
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
@Tag(name = "Persona", description = "Controlador de personas y autenticación")
@Slf4j
public class PersonaController {

    private final PersonaService personaService;
    private final JwtService jwtService;
    private final TokenRepository tokenRepository;
    private final Executor asyncExecutor;

    @Autowired
    public PersonaController(PersonaService personaService, JwtService jwtService,
                             TokenRepository tokenRepository,
                             @Qualifier("asyncExecutor") Executor asyncExecutor) {
        this.personaService = personaService;
        this.jwtService = jwtService;
        this.tokenRepository = tokenRepository;
        this.asyncExecutor = asyncExecutor;
    }

    @PostMapping("/QFZServer/personas")
    @Operation(summary = "Registrar nueva persona")
    public CompletableFuture<ResponseEntity<PersonaDto>> save(@RequestBody PersonaDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                PersonaDto creada = personaService.save(dto);
                return ResponseEntity.status(HttpStatus.CREATED).body(creada);
            } catch (IllegalArgumentException e) {
                return ResponseEntity.<PersonaDto>badRequest().build();
            }
        }, asyncExecutor);
    }

    @GetMapping("/QFZServer/personas")
    @Operation(summary = "Listar todas las personas")
    public CompletableFuture<ResponseEntity<List<PersonaDto>>> findAll() {
        return CompletableFuture.supplyAsync(() -> ResponseEntity.ok(personaService.findAll()), asyncExecutor);
    }

    @GetMapping("/QFZServer/personas/{correo}")
    @Operation(summary = "Buscar persona por correo")
    public CompletableFuture<ResponseEntity<PersonaDto>> findById(@PathVariable String correo) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return ResponseEntity.ok(personaService.findById(correo));
            } catch (RuntimeException e) {
                return ResponseEntity.<PersonaDto>notFound().build();
            }
        }, asyncExecutor);
    }

    @PutMapping("/QFZServer/personas/{correo}")
    @Operation(summary = "Actualizar persona")
    public CompletableFuture<ResponseEntity<PersonaDto>> update(@PathVariable String correo, @RequestBody PersonaDto dto) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return ResponseEntity.ok(personaService.update(correo, dto));
            } catch (RuntimeException e) {
                return ResponseEntity.<PersonaDto>notFound().build();
            }
        }, asyncExecutor);
    }

    @DeleteMapping("/QFZServer/personas/{correo}")
    @Operation(summary = "Eliminar persona")
    public CompletableFuture<ResponseEntity<Void>> delete(@PathVariable String correo) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                personaService.deletePersona(correo);
                return ResponseEntity.<Void>noContent().build();
            } catch (RuntimeException e) {
                return ResponseEntity.<Void>notFound().build();
            }
        }, asyncExecutor);
    }

    @PostMapping("/QFZServer/login")
    @Operation(summary = "Iniciar sesión")
    public CompletableFuture<ResponseEntity<AuthResponse>> login(@RequestBody LoginRequest request) {
        return CompletableFuture.supplyAsync(() -> {
            PersonaDto persona = personaService.loguear(request.getCorreo(), request.getPassword());

            List<Token> validTokens = tokenRepository.findAllByEmailAndExpiredFalseAndRevokedFalse(persona.getCorreo());
            validTokens.forEach(t -> { t.setExpired(true); t.setRevoked(true); });
            tokenRepository.saveAll(validTokens);

            String token = jwtService.generateToken(persona.getCorreo());
            String refreshToken = jwtService.generateRefreshToken(persona.getCorreo());

            Token tokenEntity = new Token();
            tokenEntity.setToken(token);
            tokenEntity.setEmail(persona.getCorreo());
            tokenEntity.setTokenType(TokenType.BEARER);
            tokenEntity.setExpired(false);
            tokenEntity.setRevoked(false);
            tokenRepository.save(tokenEntity);

            Token refreshTokenEntity = new Token();
            refreshTokenEntity.setToken(refreshToken);
            refreshTokenEntity.setEmail(persona.getCorreo());
            refreshTokenEntity.setTokenType(TokenType.REFRESH);
            refreshTokenEntity.setExpired(false);
            refreshTokenEntity.setRevoked(false);
            tokenRepository.save(refreshTokenEntity);

            return ResponseEntity.ok(AuthResponse.builder()
                    .accessToken(token)
                    .refreshToken(refreshToken)
                    .persona(persona)
                    .build());
        }, asyncExecutor);
    }

    @PostMapping("/QFZServer/logout")
    @Operation(summary = "Cerrar sesión")
    public CompletableFuture<ResponseEntity<?>> logout(HttpServletRequest request) {
        return CompletableFuture.supplyAsync(() -> {
            String authHeader = request.getHeader("Authorization");
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7);
                Token storedToken = tokenRepository.findByToken(token).orElse(null);
                if (storedToken != null) {
                    storedToken.setRevoked(true);
                    storedToken.setExpired(true);
                    tokenRepository.save(storedToken);
                    List<Token> validTokens = tokenRepository.findAllByEmailAndExpiredFalseAndRevokedFalse(storedToken.getEmail());
                    validTokens.forEach(t -> { t.setExpired(true); t.setRevoked(true); });
                    tokenRepository.saveAll(validTokens);
                }
            }
            return ResponseEntity.ok("Logout exitoso");
        }, asyncExecutor);
    }

    @PostMapping("/QFZServer/refresh-token")
    @Operation(summary = "Refrescar token")
    public CompletableFuture<ResponseEntity<?>> refreshToken(@RequestBody RefreshTokenRequest request) {
        return CompletableFuture.supplyAsync(() -> {
            String refreshToken = request.getRefreshToken();
            if (refreshToken == null) {
                return ResponseEntity.badRequest().body("Token de refresco es requerido");
            }

            Token storedToken = tokenRepository.findByToken(refreshToken).orElse(null);
            if (storedToken == null || storedToken.isExpired() || storedToken.isRevoked()
                    || storedToken.getTokenType() != TokenType.REFRESH) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Token de refresco invalido");
            }

            if (!jwtService.isTokenValid(refreshToken)) {
                storedToken.setExpired(true);
                storedToken.setRevoked(true);
                tokenRepository.save(storedToken);
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Token expirado");
            }

            String email = jwtService.extractUsername(refreshToken);
            storedToken.setExpired(true);
            storedToken.setRevoked(true);
            tokenRepository.save(storedToken);

            String newToken = jwtService.generateToken(email);
            String newRefreshToken = jwtService.generateRefreshToken(email);

            Token newTokenEntity = new Token();
            newTokenEntity.setToken(newToken);
            newTokenEntity.setEmail(email);
            newTokenEntity.setTokenType(TokenType.BEARER);
            newTokenEntity.setExpired(false);
            newTokenEntity.setRevoked(false);
            tokenRepository.save(newTokenEntity);

            Token newRefreshTokenEntity = new Token();
            newRefreshTokenEntity.setToken(newRefreshToken);
            newRefreshTokenEntity.setEmail(email);
            newRefreshTokenEntity.setTokenType(TokenType.REFRESH);
            newRefreshTokenEntity.setExpired(false);
            newRefreshTokenEntity.setRevoked(false);
            tokenRepository.save(newRefreshTokenEntity);

            try {
                PersonaDto persona = personaService.findById(email);
                return ResponseEntity.ok(AuthResponse.builder()
                        .accessToken(newToken)
                        .refreshToken(newRefreshToken)
                        .persona(persona)
                        .build());
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
        }, asyncExecutor);
    }
}
