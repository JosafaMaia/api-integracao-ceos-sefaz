package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos;

import java.time.LocalDate;
import lombok.Builder;
import lombok.Getter;

/** DTO que encapsula os parâmetros de entrada para a consulta de empresas na package Oracle. */
@Getter
@Builder
public class PckCompanieConInput {
  private String nome;
  private String cnpj;
  private String registroEstadual;
  private LocalDate dataInicial;
  private LocalDate dataFinal;
  private int pagina;
}
