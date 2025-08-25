package br.gov.ma.sefaz.ceos.api.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ContatoPessoaIntegradaResponse(
    @JsonProperty("createdAt") String dataCriacao,
    @JsonProperty("updatedAt") String dataAtualizacao,
    @JsonProperty("value") String contato) {}
