package cl.duoc.mineria.palas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class PalaRequestDTO {

    // Modelo de la pala minera
    @NotBlank(message = "El modelo de la pala es obligatorio")
    private String modelo;

    // Sector del rajo donde trabaja la pala
    @NotBlank(message = "El sector es obligatorio")
    private String sector;

    // Estado operativo permitido
    @NotBlank(message = "El estado operativo es obligatorio")

    @Pattern(
        regexp = "OPERATIVA|FALLA_MECANICA|MANTENCION",
        message = "Estado inválido. Valores permitidos: OPERATIVA, FALLA_MECANICA o MANTENCION"
    )

    private String estadoOperativo;
}