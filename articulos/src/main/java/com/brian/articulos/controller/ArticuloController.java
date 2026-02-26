package com.brian.articulos.controller;

import com.brian.articulos.model.Articulo;
import com.brian.articulos.service.ArticuloService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ExampleObject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Tag(
    name = "Artículos",
    description = "Endpoints para la gestión de artículos"
)
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/articulos")
public class ArticuloController {

    @Autowired
    private ArticuloService articuloService;

    // =========================
    // GET: LISTAR ARTÍCULOS
    // =========================
    @Operation(
        summary = "Obtiene todos los artículos",
        description = "Devuelve la lista completa de artículos registrados"
    )
    @ApiResponse(
        responseCode = "200",
        description = "Lista de artículos obtenida correctamente",
        content = @Content(
            schema = @Schema(implementation = Articulo.class)
        )
    )
    @GetMapping
    public List<Articulo> obtenerTodos() {
        return articuloService.listarTodos();
    }

    // =========================
    // POST: CREAR ARTÍCULO
    // =========================
    @Operation(
        summary = "Crea un nuevo artículo",
        description = "Valida que el nombre no sea vacío y que el precio sea mayor a 0",
        responses = {
            @ApiResponse(
                responseCode = "201",
                description = "Artículo creado exitosamente",
                content = @Content(
                    schema = @Schema(implementation = Articulo.class),
                    examples = @ExampleObject(
                        name = "Respuesta exitosa",
                        value = "{\"id\":1,\"nombre\":\"Laptop\",\"precio\":2500}"
                    )
                )
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Error de validación de negocio",
                content = @Content(
                    examples = @ExampleObject(
                        name = "Error de validación",
                        value = "{\"status\":400,\"message\":\"El nombre es obligatorio\"}"
                    )
                )
            )
        }
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Articulo crear(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Objeto Artículo a registrar",
            content = @Content(
                schema = @Schema(implementation = Articulo.class),
                examples = @ExampleObject(
                    name = "Ejemplo de envío",
                    value = "{\"nombre\":\"Teclado\",\"precio\":120}"
                )
            )
        )
        @RequestBody Articulo articulo
    ) {
        try {
            return articuloService.guardar(articulo);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                e.getMessage()
            );
        }
    }
}