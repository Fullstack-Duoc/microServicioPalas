package cl.duoc.mineria.palas.exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Clase que representa la estructura JSON de errores
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ErrorDetalle {

    // Fecha y hora exacta del error
    private LocalDateTime timestamp;

    // Mensaje amigable del error
    private String mensaje;

    // Ruta o detalles adicionales
    private String detalles;
}