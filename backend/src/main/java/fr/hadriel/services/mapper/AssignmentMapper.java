package fr.hadriel.services.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import fr.hadriel.model.Assignment;
import fr.hadriel.model.dto.AssignmentCreateDTO;
import fr.hadriel.model.dto.AssignmentDTO;
import fr.hadriel.model.dto.AssignmentUpdateDTO;

@Mapper(componentModel = "spring", uses = {EmployeeMapper.class})
public interface AssignmentMapper {
    public static final AssignmentMapper Instance = Mappers.getMapper(AssignmentMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "assignee", ignore = true)
    @Mapping(target = "function", ignore = true)
    @Mapping(target = "restaurant", ignore = true)
    Assignment toEntity(AssignmentCreateDTO dto);
    AssignmentDTO toDto(Assignment entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "assignee", ignore = true)
    @Mapping(target = "function", ignore = true)
    @Mapping(target = "restaurant", ignore = true)
    @Mapping(target = "beginDate", ignore = true)
    void copy(AssignmentUpdateDTO dto, @MappingTarget Assignment entity);
}
