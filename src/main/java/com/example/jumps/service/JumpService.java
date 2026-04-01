package com.example.jumps.service;

import com.example.jumps.entity.Jump;
import com.example.jumps.repository.JumpRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JumpService {

    private final JumpRepository repository;

    public JumpService(JumpRepository repository) {
        this.repository = repository;
    }

    public List<Jump> findAll() {
        return repository.findAll();
    }

    public Jump findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jump not found"));
    }

    public Jump save(Jump jump) {
        return repository.save(jump);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}