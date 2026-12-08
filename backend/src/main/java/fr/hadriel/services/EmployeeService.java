package fr.hadriel.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import fr.hadriel.model.dto.EmployeeCreateDTO;
import fr.hadriel.model.dto.EmployeeDTO;
import fr.hadriel.model.dto.EmployeeUpdateDTO;
import fr.hadriel.repositories.EmployeeRepository;
import fr.hadriel.services.mapper.EmployeeMapper;

@Service
public class EmployeeService {

    private final EmployeeMapper employeeMapper;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public EmployeeService(
        EmployeeMapper employeeMapper, 
        EmployeeRepository employeeRepository,
        PasswordEncoder passwordEncoder) {
        this.employeeMapper = employeeMapper;
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public EmployeeDTO create(EmployeeCreateDTO dto) {
        var entity = employeeMapper.toEntity(dto);
        entity.setPassword(passwordEncoder.encode(dto.getPassword()));

        entity = employeeRepository.save(entity);

        return employeeMapper.toDto(entity);
    }

    public EmployeeDTO update(long id, EmployeeUpdateDTO dto) {
        var entity = employeeRepository.findById(id).orElseThrow();

        employeeMapper.copy(dto, entity);
        entity = employeeRepository.save(entity);

        return employeeMapper.toDto(entity);
    }

    public void delete(long id) {
        employeeRepository.deleteById(id);
    }

    public Optional<EmployeeDTO> find(long id) {
        return employeeRepository.findById(id).map(employeeMapper::toDto);
    }

    public List<EmployeeDTO> all() {
        return employeeRepository.findAll().stream()
            .map(employeeMapper::toDto)
            .collect(Collectors.toList());
    }

    public List<EmployeeDTO> allIdle() {
        return employeeRepository.findIdleEmployees().stream()
            .map(employeeMapper::toDto)
            .collect(Collectors.toList());
    }
}
