package br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request;

import br.gov.ma.sefaz.ceos.api.application.validation.AtLeastOneOf;

import java.time.LocalDate;


@AtLeastOneOf(
        fields = {"cpf", "name", "rg"},
        message = "É obrigatório fornecer um dos seguintes filtros: cpf, name ou rg."
)
public record PersonFilter(


        LocalDate startDate,
        LocalDate endDate,

        String cpf,
        String name,
        String rg,
        int page
) {
}