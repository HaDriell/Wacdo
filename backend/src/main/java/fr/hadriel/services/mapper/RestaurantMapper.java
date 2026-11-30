package fr.hadriel.services.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import fr.hadriel.model.Restaurant;
import fr.hadriel.model.dto.RestaurantCreateDTO;
import fr.hadriel.model.dto.RestaurantUpdateDTO;

@Mapper(componentModel = "spring")
public interface RestaurantMapper {
    public static final RestaurantMapper Instance = Mappers.getMapper(RestaurantMapper.class);

    @Mapping(target = "id", ignore = true)
    Restaurant toEntity(RestaurantCreateDTO dto);

    @Mapping(target = "id", ignore = true)
    void copy(RestaurantUpdateDTO dto, @MappingTarget Restaurant entity);
}
