package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos;

import java.time.LocalDate;
import lombok.Builder;
import lombok.Getter;

/** DTO que encapsula os parâmetros de entrada para a consulta de pessoas na package Oracle. */
@Getter
@Builder
public class PckPersonConInput {
  private String cpf;
  private String nome;
  private String rg;
  private LocalDate dataInicial;
  private LocalDate dataFinal;
  private int pagina;
}
