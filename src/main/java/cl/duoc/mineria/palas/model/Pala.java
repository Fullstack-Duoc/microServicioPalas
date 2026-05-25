package cl.duoc.mineria.palas.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "palas")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
//ORDENA LOS RESULTADOS DE POSTMAN
@JsonPropertyOrder({
    "id",
    "modelo",
    "sector",
    "estadoOperativo",
    "fechaRegistro"
})

public class Pala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "modelo", nullable = false, length = 100)
    private String modelo;

    @Column(name = "sector", nullable = false, length = 100)
    private String sector;

    @Column(name = "estado_operativo", nullable = false, length = 50)
    private String estadoOperativo;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDateTime fechaRegistro;
}
