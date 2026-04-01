package com.example.jumps.repository;

import com.example.jumps.entity.Jump;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JumpRepository extends JpaRepository<Jump, Long> {

    Optional<Jump> findByJumpNumber(int jumpNumber);
}