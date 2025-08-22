package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.util.List;
import lombok.Builder;

@Builder
public record Person(
    String updatedAt,
    String cpf,
    String name,
    String rg,
    String birthDate,
    String municipality,
    String uf,
    String origin,
    List<String> origins,
    Contact contact,
    PersonIntegrated personIntegrated) {}
