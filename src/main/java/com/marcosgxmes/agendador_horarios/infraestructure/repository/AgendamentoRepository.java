package com.marcosgxmes.agendador_horarios.infraestructure.repository;

import com.marcosgxmes.agendador_horarios.infraestructure.entity.AgendamentoEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface AgendamentoRepository extends JpaRepository<AgendamentoEntity, Long> {
  AgendamentoEntity findByServicoAndDataHoraAgendamentoBetween(String servico, LocalDateTime
      dataHoraInicio, LocalDateTime dataHoraFinal);

  @Transactional // IMPORTANTE PARA O DELETE DO CRUD
  void deleteByDataHoraAgendamentoAndCliente(LocalDateTime dataHoraAgendamento, String cliente);

  AgendamentoEntity findByDataHoraAgendamentoBetween(LocalDateTime dataHoraInicial, LocalDateTime dataHoraFinal);

  AgendamentoEntity findByDataHoraAgendamentoAndCliente(LocalDateTime dataHoraAgendamento, String cliente);

}
