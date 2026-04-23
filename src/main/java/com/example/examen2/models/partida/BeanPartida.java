package com.example.examen2.models.partida;


import com.example.examen2.models.jugador.BeanJugador;
import com.example.examen2.models.tiro.BeanTiro;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "partida")
public class BeanPartida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate fecha;
    private Integer apuesta;

    @ManyToOne
    @JoinColumn(name = "id_jugador")
    private BeanJugador jugador;

    @OneToMany(mappedBy = "partida")
    private List<BeanTiro> tiros;

    @Enumerated(EnumType.STRING)
    private ENUM_ESTADO estado;
}
