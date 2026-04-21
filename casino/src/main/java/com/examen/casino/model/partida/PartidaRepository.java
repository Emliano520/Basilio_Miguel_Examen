package com.examen.casino.model.partida;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartidaRepository extends JpaRepository<BeanPartida, Long> {

    List<BeanPartida> findByJugadorIdOrderByFechaDesc(Long jugadorId);
}
