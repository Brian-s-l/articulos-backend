package com.brian.articulos.controller;

import com.brian.articulos.model.Producto;
import com.brian.articulos.service.ProductoService;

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
    name = "Productos",
    description = "Endpoints para la gestión de productos"
)
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // =========================
    // GET: LISTAR PRODUCTOS
    // =========================
    @Operation(
        summary = "Obtiene todos los productos",
        description = "Devuelve la lista completa de productos registrados"
    )
    @ApiResponse(
        responseCode = "200",
        description = "Lista de productos obtenida correctamente",
        content = @Content(
            schema = @Schema(implementation = Producto.class)
        )
    )
    @GetMapping
    public List<Producto> obtenerTodos() {
        return productoService.listarTodos();
    }

    // =========================
    // POST: CREAR PRODUCTO
    // =========================
    @Operation(
        summary = "Crea un nuevo producto",
        description = "Valida que el nombre no sea vacío y que el precio sea mayor a 0",
        responses = {
            @ApiResponse(
                responseCode = "201",
                description = "Producto creado exitosamente",
                content = @Content(
                    schema = @Schema(implementation = Producto.class),
                    examples = @ExampleObject(
                        name = "Respuesta exitosa",
                        value = "{\"id\":2,\"nombre\":\"Mouse\",\"precio\":50}"
                    )
                )
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Error de validación de negocio",
                content = @Content(
                    examples = @ExampleObject(
                        name = "Error de validación",
                        value = "{\"status\":400,\"message\":\"El precio debe ser mayor a 0\"}"
                    )
                )
            )
        }
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Producto crear(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Objeto Producto a registrar",
            content = @Content(
                schema = @Schema(implementation = Producto.class),
                examples = @ExampleObject(
                    name = "Ejemplo de envío",
                    value = "{\"nombre\":\"Monitor\",\"precio\":350}"
                )
            )
        )
        @RequestBody Producto producto
    ) {
        try {
            return productoService.guardar(producto);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                e.getMessage()
            );
        }
    }
}