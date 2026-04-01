package com.example.jumps.controller;

import com.example.jumps.entity.Jump;
import com.example.jumps.service.JumpService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jumps")
@CrossOrigin // wichtig für Angular
public class JumpController {

    private final JumpService service;

    public JumpController(JumpService service) {
        this.service = service;
    }

    @GetMapping
    public List<Jump> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Jump getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Jump create(@RequestBody Jump jump) {
        return service.save(jump);
    }

    @PutMapping("/{id}")
    public Jump update(@PathVariable Long id, @RequestBody Jump jump) {
        jump.setId(id);
        return service.save(jump);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}