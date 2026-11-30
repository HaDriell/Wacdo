package fr.hadriel.controllers;

import org.springframework.web.bind.annotation.RestController;

import fr.hadriel.model.Restaurant;
import fr.hadriel.model.dto.AssignmentDTO;
import fr.hadriel.model.dto.RestaurantCreateDTO;
import fr.hadriel.model.dto.RestaurantUpdateDTO;
import fr.hadriel.services.AssignmentService;
import fr.hadriel.services.RestaurantService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;





@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    private final AssignmentService assignmentService;
    private final RestaurantService restaurantService;

    public RestaurantController(
        AssignmentService assignmentService,
        RestaurantService restaurantService) {
        this.assignmentService = assignmentService;
        this.restaurantService = restaurantService;
    }

    @PostMapping
    public ResponseEntity<Restaurant> create(@RequestBody RestaurantCreateDTO dto) {
        var result = restaurantService.create(dto);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Restaurant>> all() {
        var result = restaurantService.all();
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> one(@PathVariable long id) {
        return restaurantService.find(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Restaurant> update(@PathVariable long id, @RequestBody RestaurantUpdateDTO dto) {
        try {
            var result = restaurantService.update(id, dto);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        restaurantService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/assignments")
    public ResponseEntity<List<AssignmentDTO>> assignments(@PathVariable long id) {
        var assignments = assignmentService.allWithRestaurantId(id);
        return ResponseEntity.ok(assignments);
    }

}
