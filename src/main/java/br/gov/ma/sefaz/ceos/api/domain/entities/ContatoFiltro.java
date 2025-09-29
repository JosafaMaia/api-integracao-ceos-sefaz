package br.gov.ma.sefaz.ceos.api.domain.entities;

import lombok.Builder;

@Builder
public record ContatoFiltro(String contato, Integer pagina) {}
