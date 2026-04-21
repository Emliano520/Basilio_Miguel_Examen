package com.examen.casino.controller.partida;

import com.examen.casino.controller.dtos.IniciarPartidaDTO;
import com.examen.casino.model.partida.BeanPartida;
import com.examen.casino.model.tiro.BeanTiro;
import com.examen.casino.service.partida.PartidaService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/partidas")
public class PartidaController {

    private final PartidaService partidaService;

    public PartidaController(PartidaService partidaService) {
        this.partidaService = partidaService;
    }

    @PostMapping("/iniciar")
    public BeanPartida iniciarPartida(@RequestBody IniciarPartidaDTO dto) {
        return partidaService.iniciarPartida(dto.getJugadorId(), dto.getApuesta());
    }

    @PostMapping("/{id}/tirar")
    public BeanTiro realizarTiro(@PathVariable Long id) {
        return partidaService.realizarTiro(id);
    }

    @PutMapping("/{id}/finalizar")
    public BeanPartida finalizarPartida(@PathVariable Long id) {
        return partidaService.finalizarPartidaManual(id);
    }
}
