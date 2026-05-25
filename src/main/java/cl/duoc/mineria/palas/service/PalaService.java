package cl.duoc.mineria.palas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import cl.duoc.mineria.palas.dto.PalaRequestDTO;
import cl.duoc.mineria.palas.dto.PalaResponseDTO;
import cl.duoc.mineria.palas.exception.ResourceNotFoundException;
import cl.duoc.mineria.palas.mapper.PalaMapper;
import cl.duoc.mineria.palas.model.Pala;
import cl.duoc.mineria.palas.repository.PalaRepository;

@Service
public class PalaService {

    // Inyección del repository para acceder a PostgreSQL
    @Autowired
    private PalaRepository palaRepository;

    // Inyección del mapper para convertir DTO ↔ Entity
    @Autowired
    private PalaMapper palaMapper;

    @Autowired
    private WebClient webClient;

    // 1. OBTENER TODAS LAS PALAS
    public List<PalaResponseDTO> getAllPalas() {

        // Busca todas las palas ordenadas por ID ascendente
        return palaRepository.findAll(Sort.by(Sort.Direction.ASC, "id"))

                // Convierte la lista a Stream
                .stream()

                // Convierte cada entidad Pala en ResponseDTO
                .map(palaMapper::toResponseDTO)

                // Convierte nuevamente a lista
                .toList();
    }

    // 2. OBTENER PALA POR ID
    public PalaResponseDTO getById(Long id) {

        // Busca la pala en base de datos
        Pala pala = palaRepository.findById(id)

                // Si no existe lanza excepción personalizada
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Pala no encontrada con el ID: " + id));

        // Convierte Entity -> ResponseDTO
        return palaMapper.toResponseDTO(pala);
    }

    // 3. GUARDAR NUEVA PALA
    public PalaResponseDTO savePala(PalaRequestDTO dto) {

        // Validación para evitar modelos duplicados
        if (palaRepository.findByModelo(dto.getModelo()).isPresent()) {

            throw new IllegalArgumentException(
                    "El modelo '" + dto.getModelo() +
                    "' ya se encuentra registrado.");
        }

        // Convierte DTO -> Entity
        Pala pala = palaMapper.toEntity(dto);

        // Guarda en PostgreSQL
        Pala palaGuardada = palaRepository.save(pala);

        // Convierte Entity -> ResponseDTO
        return palaMapper.toResponseDTO(palaGuardada);
    }

    // 4. ELIMINAR PALA
    public void deletePala(Long id) {

        // Verifica si la pala existe antes de eliminar
        if (!palaRepository.existsById(id)) {

            throw new ResourceNotFoundException(
                    "No se puede eliminar. Pala no encontrada con el ID: " + id);
        }

        // Elimina por ID
        palaRepository.deleteById(id);
    }

    // 5. ACTUALIZAR PALA
    public PalaResponseDTO updatePala(Long id, PalaRequestDTO dto) {

        // Busca la pala existente
        Pala palaExistente = palaRepository.findById(id)

                // Si no existe lanza excepción
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "No se puede actualizar. Pala no encontrada con el ID: " + id));

        // Actualiza atributos
        palaExistente.setModelo(dto.getModelo());
        palaExistente.setSector(dto.getSector());
        palaExistente.setEstadoOperativo(dto.getEstadoOperativo());

        // Guarda cambios
        Pala palaActualizada = palaRepository.save(palaExistente);

        // Convierte a ResponseDTO
        return palaMapper.toResponseDTO(palaActualizada);
    }
}