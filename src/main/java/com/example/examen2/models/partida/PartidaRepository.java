package com.example.examen2.models.partida;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PartidaRepository extends JpaRepository<BeanPartida, Long> {
    BeanPartida findByIdPartida(Long id);
}
