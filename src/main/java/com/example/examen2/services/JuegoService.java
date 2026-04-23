package com.example.examen2.services;

import com.example.examen2.models.jugador.BeanJugador;
import com.example.examen2.models.jugador.JugadorRepository;
import com.example.examen2.models.partida.BeanPartida;
import com.example.examen2.models.partida.ENUM_ESTADO;
import com.example.examen2.models.partida.PartidaRepository;
import com.example.examen2.models.tiro.BeanTiro;
import com.example.examen2.models.tiro.TiroRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;
import java.util.Random;

@Service
public class JuegoService {
private final JugadorRepository jugadorRepository;
private final PartidaRepository partidaRepository;
private final TiroRepository tiroRepository;

    public JuegoService(JugadorRepository jugadorRepository, PartidaRepository partidaRepository, TiroRepository tiroRepository) {
        this.jugadorRepository = jugadorRepository;
        this.partidaRepository = partidaRepository;
        this.tiroRepository = tiroRepository;
    }


    public BeanPartida IniciarPartida(Long idJugador, int apuesta){
        BeanJugador jugador = jugadorRepository.findById(idJugador);

        if(jugador.isActivo() == false){
            throw new RuntimeException("Jugador inactivo");
        }
        if(jugador.getSaldo()<apuesta){
            throw new RuntimeException("Saldo insuficiente");
        }

        jugador.setSaldo(jugador.getSaldo()-apuesta);
        jugadorRepository.save(jugador);

        BeanPartida partida = new BeanPartida();
        partida.setJugador(jugador);
        partida.setApuesta(apuesta);
        partida.setEstado(ENUM_ESTADO.EN_JUEGO);
        partida.setFecha(LocalDate.now());

        return partidaRepository.save(partida);
    }

    public BeanTiro RealizarTiro(Long idPartida){
        BeanPartida partida = partidaRepository.findByIdPartida(idPartida);
        BeanJugador jugador = jugadorRepository.findByPartida(idPartida);

        Random r = new Random();
        int dado1 = r.nextInt(6) + 1;
        int dado2 = r.nextInt(6) + 1;

        int suma = dado1 + dado2;
        BeanTiro tiro = new BeanTiro();
        tiro.setValorDado1(dado1);
        tiro.setValorDado2(dado2);
        tiro.setSuma(suma);

        if ( suma == 7 || suma == 11) {
            tiro.setEsGanador(true);
            jugador.setSaldo(jugador.getSaldo()+(partida.getApuesta()*2));
            partida.setEstado(ENUM_ESTADO.FINALIZADA);
            return tiroRepository.save(tiro);
        } else if(suma == 2 || suma == 3 || suma == 12) {
            tiro.setEsGanador(false);
            partida.setEstado(ENUM_ESTADO.FINALIZADA);
            return tiroRepository.save(tiro);
        } else {
            partida.setEstado(ENUM_ESTADO.EN_JUEGO);
            return tiroRepository.save(tiro);
        }
    }
}
