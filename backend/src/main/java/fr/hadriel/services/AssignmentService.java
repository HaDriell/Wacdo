package fr.hadriel.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import fr.hadriel.model.dto.AssignmentCreateDTO;
import fr.hadriel.model.dto.AssignmentDTO;
import fr.hadriel.model.dto.AssignmentUpdateDTO;
import fr.hadriel.repositories.AssignmentRepository;
import fr.hadriel.repositories.EmployeeRepository;
import fr.hadriel.repositories.FunctionRepository;
import fr.hadriel.repositories.RestaurantRepository;
import fr.hadriel.services.mapper.AssignmentMapper;

@Service 
public class AssignmentService {
    
    private final AssignmentMapper assignmentMapper;
    private final AssignmentRepository assignmentRepository;
    private final EmployeeRepository employeeRepository;
    private final FunctionRepository functionRepository;
    private final RestaurantRepository restaurantRepository;

    public AssignmentService(
        AssignmentMapper assignmentMapper,
        AssignmentRepository assignmentRepository,
        EmployeeRepository employeeRepository,
        FunctionRepository functionRepository,
        RestaurantRepository restaurantRepository) {
        this.assignmentMapper = assignmentMapper;
        this.assignmentRepository = assignmentRepository;
        this.employeeRepository = employeeRepository;
        this.functionRepository = functionRepository;
        this.restaurantRepository = restaurantRepository;
    }

    public AssignmentDTO create(AssignmentCreateDTO dto) {
        var assignee = employeeRepository.findById(dto.getAssignee()).orElseThrow();
        var function = functionRepository.findById(dto.getFunction()).orElseThrow();
        var restaurant = restaurantRepository.findById(dto.getRestaurant()).orElseThrow();

        var entity = assignmentMapper.toEntity(dto);
        entity.setAssignee(assignee);
        entity.setFunction(function);
        entity.setRestaurant(restaurant);

        entity = assignmentRepository.save(entity);

        return assignmentMapper.toDto(entity);
    }

    public AssignmentDTO update(long id, AssignmentUpdateDTO dto) {
        var assignee = employeeRepository.findById(dto.getAssignee()).orElseThrow();

        var entity = assignmentRepository.findById(id).orElseThrow();
        assignmentMapper.copy(dto, entity);
        entity.setAssignee(assignee);

        entity = assignmentRepository.save(entity);

        return assignmentMapper.toDto(entity);
    }

    public void delete(long id) {
        assignmentRepository.deleteById(id);
    }

    public Optional<AssignmentDTO> find(long id) {
        return assignmentRepository.findById(id).map(assignmentMapper::toDto);
    }

    public List<AssignmentDTO> all() {
        return assignmentRepository.findAll().stream()
            .map(assignmentMapper::toDto)
            .collect(Collectors.toList());
    }

    public List<AssignmentDTO> allWithAssigneeId(long assigneeId) {
        return assignmentRepository.findByAssigneeId(assigneeId).stream()
            .map(assignmentMapper::toDto)
            .collect(Collectors.toList());
    }

    public List<AssignmentDTO> allWithRestaurantId(long restaurantId) {
        return assignmentRepository.findByRestaurantId(restaurantId).stream()
            .map(assignmentMapper::toDto)
            .collect(Collectors.toList());
    }
}
