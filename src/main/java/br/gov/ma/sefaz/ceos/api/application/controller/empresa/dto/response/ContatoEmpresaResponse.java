package br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/** DTO para representar a resposta da API com os dados de contatos de uma empresa. */
public record ContatoEmpresaResponse(
    String name,
    String cnpj,
    String municipality,
    String uf,
    String email,
    String phone,
    @JsonProperty("origin") List<String> origins) {}
