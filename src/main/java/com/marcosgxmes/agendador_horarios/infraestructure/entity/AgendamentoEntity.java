package com.marcosgxmes.agendador_horarios.infraestructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

// ACESSAR ATRIBUTOS QUE ESTÃO NA ENTITY
@Getter
@Setter

// CONSTRUTORES
@NoArgsConstructor
@AllArgsConstructor

@Entity                          // COMUNICA O SPRING QUE ESTA É A MINHA ENTITY
@Table(name = "agendamento")    // NOME DA TABELA

public class AgendamentoEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY) // GERA ID AUTOMATICAMENTE
  private Long id;
  private String servico;
  private String profissional;
  private LocalDateTime dataHoraAgendamento;
  private String cliente;
  private String telefoneCliente;
  private LocalDateTime dataInsercao = LocalDateTime.now();

}
