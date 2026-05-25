package cl.duoc.mineria.palas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class PalaResponseDTO {

    // ID único de la pala
    private Long id;

    // Modelo de maquinaria minera
    private String modelo;

    // Sector asignado en el rajo
    private String sector;

    // Estado actual de la pala
    private String estadoOperativo;
}