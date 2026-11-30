package fr.hadriel.services;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import fr.hadriel.model.Restaurant;
import fr.hadriel.model.dto.RestaurantCreateDTO;
import fr.hadriel.model.dto.RestaurantUpdateDTO;
import fr.hadriel.repositories.RestaurantRepository;
import fr.hadriel.services.mapper.RestaurantMapper;
import fr.hadriel.specifications.RestaurantSpecifications;

@Service
public class RestaurantService {

    private final RestaurantMapper restaurantMapper;
    private final RestaurantRepository restaurantRepository;

    public RestaurantService(
        RestaurantMapper restaurantMapper,
        RestaurantRepository restaurantRepository) {
        this.restaurantMapper = restaurantMapper;
        this.restaurantRepository = restaurantRepository;
    }

    public Restaurant create(RestaurantCreateDTO dto) {
        var entity = restaurantMapper.toEntity(dto);
        return restaurantRepository.save(entity);
    }

    public Restaurant update(long id, RestaurantUpdateDTO dto) {
        var entity = restaurantRepository.findById(id).orElseThrow();
        
        restaurantMapper.copy(dto, entity);

        return restaurantRepository.save(entity);
    }

    public void delete(long id) {
        restaurantRepository.deleteById(id);
    }

    public Optional<Restaurant> find(long id) {
        return restaurantRepository.findById(id);
    }

    public List<Restaurant> all() {
        return restaurantRepository.findAll();
    }

    public List<Restaurant> filtered(String name, String zipCode, String city) {
        Specification<Restaurant> spec = Specification
            .where(RestaurantSpecifications.hasName(name))
            .and(RestaurantSpecifications.hasZipCode(zipCode))
            .and(RestaurantSpecifications.inCity(city));
        
        return restaurantRepository.findAll(spec);
    }
}
