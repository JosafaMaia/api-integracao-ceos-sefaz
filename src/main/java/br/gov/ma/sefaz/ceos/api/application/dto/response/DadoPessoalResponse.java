package br.gov.ma.sefaz.ceos.api.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DadoPessoalResponse(
    @JsonProperty("updated_at") String dataAtualizacao,
    @JsonProperty("cpf") String cpf,
    @JsonProperty("name") String nome,
    String rg,
    @JsonProperty("birth_date") String dataNascimento,
    @JsonProperty("municipality") String municipio,
    String uf) {}
