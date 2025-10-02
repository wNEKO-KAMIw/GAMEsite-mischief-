package com.example.gamesite.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gamesite.entity.Game;

public interface GameRepository extends JpaRepository<Game, Long> {
}
