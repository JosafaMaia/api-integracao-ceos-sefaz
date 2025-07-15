package br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response;


public record PersonResponse(
        String cpf,
        String name,
        String rg,
        String birthDate
) {
}