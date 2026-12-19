package com.marcosgxmes.agendador_horarios.controller;

import com.marcosgxmes.agendador_horarios.infraestructure.entity.AgendamentoEntity;
import com.marcosgxmes.agendador_horarios.services.AgendamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController       // API REST
@RequestMapping("/agendamentos")
@RequiredArgsConstructor // CONSTRUTORES DE INJEÇÃO DE DEPENDÊNCIA

public class AgendamentoController {
  private final AgendamentoService agendamentoService;

  @PostMapping // QUEM VAI SALVAR

  // RETORNAR O SAVE E TRATAR EXCEÇÕES
  public ResponseEntity<AgendamentoEntity> salvarAgendamento(@RequestBody AgendamentoEntity agendamentoEntity) {
    return ResponseEntity.ok().body(agendamentoService.salvarAgendamento(agendamentoEntity));
  }

  @DeleteMapping
  public ResponseEntity<Void> deletarAgendamento(@RequestParam String cliente,
                                                 @RequestParam LocalDateTime dataHoraAgendamento) {

    agendamentoService.deletarAgendamento(dataHoraAgendamento, cliente);
    return ResponseEntity.noContent().build();
  }

  @GetMapping
  public ResponseEntity<List<AgendamentoEntity>> buscarAgendamentosDia(@RequestParam LocalDate data) {
    return ResponseEntity.ok().body(agendamentoService.buscarAgendamentosDia(data));
  }

  @PutMapping
  public ResponseEntity<AgendamentoEntity> alterarAgendamentos(@RequestBody AgendamentoEntity agendamento,
                                                               @RequestParam String cliente,
                                                               @RequestParam LocalDateTime dataHoraAgendamento) {
    return ResponseEntity.accepted().body(agendamentoService.alterarAgendamento(agendamento, cliente, dataHoraAgendamento));
  }
}
