package br.gov.ma.sefaz.ceos.api.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record OrigemResponse(
    @JsonProperty("origem") String origem, @JsonProperty("descricao") String descricao) {}
