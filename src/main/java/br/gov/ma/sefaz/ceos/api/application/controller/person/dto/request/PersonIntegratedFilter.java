package br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request;

import br.gov.ma.sefaz.ceos.api.application.validation.AtLeastOneOf;

@AtLeastOneOf(
        fields = {"cpf"},
        message = "É obrigatório fornecer cpf."
)
public record PersonIntegratedFilter(
        String cpf
) {
}
