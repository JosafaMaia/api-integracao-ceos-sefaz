package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.time.LocalDate;
import java.util.List;

import lombok.Builder;

@Builder
public record Companie(
    String name, 
    String cnpj, 
    String stateRegistration, 
    String nomeFantasia, 
    LocalDate dataInicio, 
    List<String> origins
  ) {
}
