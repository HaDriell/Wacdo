package fr.hadriel.services.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import fr.hadriel.model.Function;
import fr.hadriel.model.dto.FunctionCreateDTO;
import fr.hadriel.model.dto.FunctionUpdateDTO;

@Mapper(componentModel = "spring")
public interface FunctionMapper {
    public static final FunctionMapper Instance = Mappers.getMapper(FunctionMapper.class);

    @Mapping(target = "id", ignore = true)
    Function toEntity(FunctionCreateDTO dto);

    @Mapping(target = "id", ignore = true)
    void copy(FunctionUpdateDTO dto, @MappingTarget Function entity);
}
