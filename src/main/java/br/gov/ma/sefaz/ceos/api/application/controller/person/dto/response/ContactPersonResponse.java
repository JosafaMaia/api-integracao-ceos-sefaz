package br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** DTO para representar a resposta da API com os dados de contatos de uma pessoa. */
public record ContactPersonResponse(
    String name,
    String cpf,
    String municipality,
    String uf,
    String email,
    String phone,
    @JsonProperty("origem") List<String> origins) {}
