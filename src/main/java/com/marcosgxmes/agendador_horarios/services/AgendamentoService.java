package com.marcosgxmes.agendador_horarios.services;

import com.marcosgxmes.agendador_horarios.infraestructure.entity.AgendamentoEntity;
import com.marcosgxmes.agendador_horarios.infraestructure.repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor // INJEÇÃO DE DEPENDÊNCIA
public class AgendamentoService {

  private final AgendamentoRepository agendamentoRepository;

  // SALVA O AGENDAMENTO E VERIFICA SE JÁ NÃO HOUVE AGENDAMENTO NO MESMO HORÁRIO
  public AgendamentoEntity salvarAgendamento(AgendamentoEntity agendamento) {
    LocalDateTime horaAgendamento = agendamento.getDataHoraAgendamento();
    LocalDateTime horaFim = agendamento.getDataHoraAgendamento().plusHours(1);

    AgendamentoEntity agendados = agendamentoRepository.findByServicoAndDataHoraAgendamentoBetween(agendamento.getServico(), horaAgendamento, horaFim);

    if (Objects.nonNull(agendados)) { // SE O AGENDAMENTO NÃO ESTIVER NULL
      throw new RuntimeException("Horário indisponível!");
    }

    return agendamentoRepository.save(agendamento);
  }

  // DELETAR UM AGENDAMENTO
  public void deletarAgendamento(LocalDateTime dataHoraAgendamento, String cliente) {
    agendamentoRepository.deleteByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);
  }

  // BUSCAR TODOS AGENDAMENTOS DO DIA
  public List<AgendamentoEntity> buscarAgendamentosDia(LocalDate data) {
    LocalDateTime primeiraHoraDia = data.atStartOfDay();
    LocalDateTime horaFinalDia = data.atTime(23, 59, 59);

    return agendamentoRepository.findByDataHoraAgendamentoBetween( primeiraHoraDia, horaFinalDia);
  }

  // EDITAR UM AGENDAMENTO
  public AgendamentoEntity alterarAgendamento(AgendamentoEntity agendamento, String cliente, LocalDateTime dataHoraAgendamento) {
    AgendamentoEntity agenda = agendamentoRepository.findByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);

    if (Objects.isNull(agenda)) {
      throw new RuntimeException("Horário não preenchido!");
    }

    agendamento.setId(agenda.getId());
    return agendamentoRepository.save(agendamento);

  }

}
