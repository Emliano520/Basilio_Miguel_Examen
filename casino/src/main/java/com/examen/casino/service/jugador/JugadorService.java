package com.examen.casino.service.jugador;

import com.examen.casino.controller.dtos.CrearJugadorDTO;
import com.examen.casino.model.jugador.BeanJugador;
import com.examen.casino.model.jugador.JugadorRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class JugadorService {

    private final JugadorRepository jugadorRepository;

    public JugadorService(JugadorRepository jugadorRepository) {
        this.jugadorRepository = jugadorRepository;
    }

    public BeanJugador crearJugador(CrearJugadorDTO dto) {
        BeanJugador jugador = new BeanJugador();
        jugador.setNombre(dto.getNombre());
        jugador.setSaldo(dto.getSaldo());
        jugador.setActivo(dto.getActivo());

        return jugadorRepository.save(jugador);
    }

    @Transactional(readOnly = true)
    public List<BeanJugador> listarJugadores() {
        return jugadorRepository.findAll();
    }

    public BeanJugador recargarSaldo(Long jugadorId, Double monto) {
        BeanJugador jugador = jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        jugador.setSaldo(jugador.getSaldo() + monto);

        return jugadorRepository.save(jugador);
    }
}
