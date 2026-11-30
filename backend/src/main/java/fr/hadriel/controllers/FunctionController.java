package fr.hadriel.controllers;

import org.springframework.web.bind.annotation.RestController;

import fr.hadriel.model.Function;
import fr.hadriel.model.dto.FunctionCreateDTO;
import fr.hadriel.model.dto.FunctionUpdateDTO;
import fr.hadriel.services.FunctionService;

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




@RestController
@RequestMapping("/api/functions")
public class FunctionController {

    private final FunctionService functionService;

    public FunctionController(FunctionService functionService) {
        this.functionService = functionService;
    }

    @PostMapping
    public ResponseEntity<Function> create(@RequestBody FunctionCreateDTO dto) {
        var result = functionService.create(dto);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Function>> all() {
        var result = functionService.all();
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Function> one(@PathVariable long id) {
        return functionService.find(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Function> update(@PathVariable long id, @RequestBody FunctionUpdateDTO dto) {
        try {
            var updatedFunction = functionService.update(id, dto);
            return ResponseEntity.ok(updatedFunction);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        functionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
