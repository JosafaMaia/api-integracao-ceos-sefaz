package br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * DTO que representa a resposta da API para uma consulta de pessoa.
 * A estrutura desta classe define o formato do JSON de saída.
 */
public record PersonResponse(
        String name,
        String cpf,
        String municipality,
        String uf,
        String rg,

        @JsonProperty("birth_date") // Garante que o nome no JSON seja "birth_date"
        String birthDate,

        List<String> origin
) {
}
