package com.example.examen2.models.jugador;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JugadorRepository extends JpaRepository<BeanJugador, Integer> {
    BeanJugador findById(Long id);

    BeanJugador findByPartida(Long idPartida);
}
