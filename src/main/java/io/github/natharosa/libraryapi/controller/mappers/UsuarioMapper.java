package io.github.natharosa.libraryapi.controller.mappers;

import io.github.natharosa.libraryapi.controller.dto.UsuarioDTO;
import io.github.natharosa.libraryapi.model.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    Usuario toEntity(UsuarioDTO dto);
}
