package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos;

import lombok.Builder;

@Builder
public record PckCompanyContactConInput(String contato, int pagina) {}
