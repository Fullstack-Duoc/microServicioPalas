package cl.duoc.mineria.palas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import cl.duoc.mineria.palas.dto.PalaRequestDTO;
import cl.duoc.mineria.palas.dto.PalaResponseDTO;
import cl.duoc.mineria.palas.service.PalaService;

@RestController

// Ruta base del microservicio
@RequestMapping("api/v1/palas")

public class PalaController {

    // Inyección del service
    @Autowired
    private PalaService palaService;

    // 1. OBTENER TODAS LAS PALAS
    @GetMapping
    public List<PalaResponseDTO> getAllPalas() {

        return palaService.getAllPalas();
    }

    // 2. OBTENER PALA POR ID
    @GetMapping("/{id}")
    public PalaResponseDTO getPalaById(
            @PathVariable Long id) {

        return palaService.getById(id);
    }

    // 3. CREAR NUEVA PALA
    @PostMapping

    // Devuelve HTTP 201 Created
    @ResponseStatus(HttpStatus.CREATED)

    public PalaResponseDTO savePala(

            // Activa validaciones del DTO
            @Valid @RequestBody PalaRequestDTO dto) {

        return palaService.savePala(dto);
    }

    // 4. ACTUALIZAR PALA
    @PutMapping("/{id}")

    public PalaResponseDTO updatePala(
            @PathVariable Long id,

            @Valid @RequestBody PalaRequestDTO dto) {

        return palaService.updatePala(id, dto);
    }

    // 5. ELIMINAR PALA
    @DeleteMapping("/{id}")

    public String deletePala(
            @PathVariable Long id) {

        palaService.deletePala(id);

        return "Pala con id "
                + id
                + " eliminada correctamente";
    }
}