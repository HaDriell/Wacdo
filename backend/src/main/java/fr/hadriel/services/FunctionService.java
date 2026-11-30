package fr.hadriel.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.hadriel.model.Function;
import fr.hadriel.model.dto.FunctionCreateDTO;
import fr.hadriel.model.dto.FunctionUpdateDTO;
import fr.hadriel.repositories.FunctionRepository;
import fr.hadriel.services.mapper.FunctionMapper;

@Service
public class FunctionService {

    private final FunctionMapper functionMapper;
    private final FunctionRepository functionRepository;

    public FunctionService(
        FunctionMapper functionMapper,
        FunctionRepository functionRepository) {
        this.functionMapper = functionMapper;
        this.functionRepository = functionRepository;
    }

    public Function create(FunctionCreateDTO dto) {
        var entity = functionMapper.toEntity(dto);
        return functionRepository.save(entity);
    }

    public Function update(long id, FunctionUpdateDTO dto) {
        var entity = functionRepository.findById(id).orElseThrow();

        functionMapper.copy(dto, entity);

        return functionRepository.save(entity);
    }

    public void delete(long id) {
        functionRepository.deleteById(id);
    }

    public Optional<Function> find(long id) {
        return functionRepository.findById(id);
    }

    public List<Function> all() {
        return functionRepository.findAll();
    }
}
