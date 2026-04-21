package com.examen.casino.controller.dtos;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter

public class CrearJugadorDTO{
    private String nombre;
    private Boolean activo;
    private Double saldo;
}