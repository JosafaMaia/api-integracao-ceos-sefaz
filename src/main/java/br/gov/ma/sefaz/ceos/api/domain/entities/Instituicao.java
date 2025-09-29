package br.gov.ma.sefaz.ceos.api.domain.entities;

import lombok.Builder;

@Builder
public record Instituicao(
    String nome, String cnpj, String codigoNaturezaJuridica, String municipio, String uf) {}
