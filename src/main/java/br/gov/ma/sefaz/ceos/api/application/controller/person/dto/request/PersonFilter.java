package br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request;

import java.time.LocalDate;


public record PersonFilter(
        LocalDate startDate,
        LocalDate endDate,
        String cpf,
        String name,
        String rg,
        int page
) {
}