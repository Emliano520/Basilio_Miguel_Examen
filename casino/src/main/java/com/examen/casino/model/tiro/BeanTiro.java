package com.examen.casino.model.tiro;

import com.examen.casino.model.partida.BeanPartida;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class BeanTiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "partida_id")
    private BeanPartida partida;

    private Integer valorDado1;

    private Integer valorDado2;

    private Integer suma;

    private Boolean esGanador;
}
