package br.gov.ma.sefaz.ceos.api.domain.entities;

import lombok.Builder;

@Builder
public record InstituicaoFiltro(
    String uf, String municipio, String nome, String cnpj, Integer pagina) {}
