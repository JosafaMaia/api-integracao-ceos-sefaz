package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos;

import lombok.Builder;

@Builder
public record PckPersonContactConInput(String contato, int pagina) {}
