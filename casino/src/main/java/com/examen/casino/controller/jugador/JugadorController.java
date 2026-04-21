package com.examen.casino.controller.jugador;

import com.examen.casino.controller.dtos.CrearJugadorDTO;
import com.examen.casino.controller.dtos.RecargarSaldoDTO;
import com.examen.casino.model.jugador.BeanJugador;
import com.examen.casino.model.partida.BeanPartida;
import com.examen.casino.service.jugador.JugadorService;
import com.examen.casino.service.partida.PartidaService;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/jugadores")
public class JugadorController {

    private final JugadorService jugadorService;
    private final PartidaService partidaService;

    public JugadorController(JugadorService jugadorService, PartidaService partidaService) {
        this.jugadorService = jugadorService;
        this.partidaService = partidaService;
    }

    @PostMapping
    public BeanJugador crearJugador(@RequestBody CrearJugadorDTO dto) {
        return jugadorService.crearJugador(dto);
    }

    @GetMapping
    public List<BeanJugador> listarJugadores() {
        return jugadorService.listarJugadores();
    }

    @PutMapping("/{id}/recargar")
    public BeanJugador recargarSaldo(@PathVariable Long id, @RequestBody RecargarSaldoDTO dto) {
        return jugadorService.recargarSaldo(id, dto.getMonto());
    }

    @GetMapping("/{id}/partidas")
    public List<BeanPartida> obtenerHistorialPartidas(@PathVariable Long id) {
        return partidaService.obtenerHistorialPartidas(id);
    }
}
