package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.util.List;

import lombok.Builder;

@Builder
public record Companie(
    String name, String cnpj, String stateRegistration, List<String> origins
  ) {
}
