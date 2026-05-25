package cl.duoc.mineria.palas.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import cl.duoc.mineria.palas.dto.PalaRequestDTO;
import cl.duoc.mineria.palas.dto.PalaResponseDTO;
import cl.duoc.mineria.palas.model.Pala;

@Component
public class PalaMapper {

    // Convierte RequestDTO a Entity
    public Pala toEntity(PalaRequestDTO dto) {

        if (dto == null) {
            return null;
        }

        Pala pala = new Pala();

        pala.setModelo(dto.getModelo());
        pala.setSector(dto.getSector());
        pala.setEstadoOperativo(dto.getEstadoOperativo());

        // Fecha automatica de registro
        pala.setFechaRegistro(LocalDateTime.now());

        return pala;
    }

    // Convierte Entity a ResponseDTO
    public PalaResponseDTO toResponseDTO(Pala pala) {

        if (pala == null) {
            return null;
        }

        PalaResponseDTO dto = new PalaResponseDTO();

        dto.setId(pala.getId());
        dto.setModelo(pala.getModelo());
        dto.setSector(pala.getSector());
        dto.setEstadoOperativo(pala.getEstadoOperativo());

        return dto;
    }
}