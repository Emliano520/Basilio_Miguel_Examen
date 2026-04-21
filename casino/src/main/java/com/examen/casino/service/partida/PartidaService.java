package com.examen.casino.service.partida;

import com.examen.casino.model.jugador.BeanJugador;
import com.examen.casino.model.jugador.JugadorRepository;
import com.examen.casino.model.partida.BeanPartida;
import com.examen.casino.model.partida.EstadoPartida;
import com.examen.casino.model.partida.PartidaRepository;
import com.examen.casino.model.tiro.BeanTiro;
import com.examen.casino.model.tiro.TiroRepository;
import java.util.List;
import java.util.Random;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PartidaService {

    private final PartidaRepository partidaRepository;
    private final JugadorRepository jugadorRepository;
    private final TiroRepository tiroRepository;
    private final Random random;

    public PartidaService(PartidaRepository partidaRepository,
                          JugadorRepository jugadorRepository,
                          TiroRepository tiroRepository) {
        this.partidaRepository = partidaRepository;
        this.jugadorRepository = jugadorRepository;
        this.tiroRepository = tiroRepository;
        this.random = new Random();
    }

    public BeanPartida iniciarPartida(Long jugadorId, Double apuesta) {
        BeanJugador jugador = jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        if (Boolean.FALSE.equals(jugador.getActivo())) {
            throw new RuntimeException("El jugador esta inactivo");
        }

        if (apuesta == null || apuesta <= 0) {
            throw new RuntimeException("La apuesta debe ser mayor a cero");
        }

        if (jugador.getSaldo() == null || jugador.getSaldo() < apuesta) {
            throw new RuntimeException("Saldo insuficiente");
        }

        jugador.setSaldo(jugador.getSaldo() - apuesta);
        jugadorRepository.save(jugador);

        BeanPartida partida = new BeanPartida();
        partida.setJugador(jugador);
        partida.setApuesta(apuesta);
        partida.setFecha(java.time.LocalDateTime.now());
        partida.setEstado(EstadoPartida.EN_JUEGO);

        return partidaRepository.save(partida);
    }

    public BeanTiro realizarTiro(Long partidaId) {
        BeanPartida partida = partidaRepository.findById(partidaId)
                .orElseThrow(() -> new RuntimeException("Partida no encontrada"));

        if (partida.getEstado() != EstadoPartida.EN_JUEGO) {
            throw new RuntimeException("La partida no esta en juego");
        }

        int valorDado1 = random.nextInt(6) + 1;
        int valorDado2 = random.nextInt(6) + 1;
        int suma = valorDado1 + valorDado2;

        BeanTiro tiro = new BeanTiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(valorDado1);
        tiro.setValorDado2(valorDado2);
        tiro.setSuma(suma);

        if (suma == 7 || suma == 11) {
            tiro.setEsGanador(true);
            partida.setEstado(EstadoPartida.FINALIZADA);

            BeanJugador jugador = partida.getJugador();
            jugador.setSaldo(jugador.getSaldo() + (partida.getApuesta() * 2));
            jugadorRepository.save(jugador);
        } else if (suma == 2 || suma == 3 || suma == 12) {
            tiro.setEsGanador(false);
            partida.setEstado(EstadoPartida.FINALIZADA);
        } else {
            tiro.setEsGanador(false);
        }

        partidaRepository.save(partida);
        return tiroRepository.save(tiro);
    }

    public BeanPartida finalizarPartidaManual(Long partidaId) {
        BeanPartida partida = partidaRepository.findById(partidaId)
                .orElseThrow(() -> new RuntimeException("Partida no encontrada"));

        if (partida.getEstado() != EstadoPartida.FINALIZADA) {
            partida.setEstado(EstadoPartida.FINALIZADA);
            partidaRepository.save(partida);
        }

        return partida;
    }

    @Transactional(readOnly = true)
    public List<BeanPartida> obtenerHistorialPartidas(Long jugadorId) {
        if (!jugadorRepository.existsById(jugadorId)) {
            throw new RuntimeException("Jugador no encontrado");
        }

        return partidaRepository.findByJugadorIdOrderByFechaDesc(jugadorId);
    }
}
