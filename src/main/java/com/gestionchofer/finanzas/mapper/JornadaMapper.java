package com.gestionchofer.finanzas.mapper;

import com.gestionchofer.finanzas.dto.JornadaRequestDTO;
import com.gestionchofer.finanzas.dto.JornadaResponseDTO;
import com.gestionchofer.finanzas.model.JornadaLaboral;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface JornadaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "gananciaNeta", ignore = true)
    @Mapping(target = "rentabilidadPorKm", ignore = true)
    JornadaLaboral toEntity(JornadaRequestDTO request);

    JornadaResponseDTO toDTO(JornadaLaboral entity);
}