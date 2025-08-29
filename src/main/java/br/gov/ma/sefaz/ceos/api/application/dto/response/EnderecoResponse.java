package br.gov.ma.sefaz.ceos.api.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record EnderecoResponse(
    @JsonProperty("createdAt") String dataCriacao,
    @JsonProperty("updatedAt") String dataAtualizacao,
    @JsonProperty("street") String logradouro,
    @JsonProperty("number") String numero,
    @JsonProperty("district") String bairro,
    @JsonProperty("complement") String complemento,
    @JsonProperty("municipality") String municipio,
    @JsonProperty("uf") String uf,
    @JsonProperty("zipCode") String cep) {}
