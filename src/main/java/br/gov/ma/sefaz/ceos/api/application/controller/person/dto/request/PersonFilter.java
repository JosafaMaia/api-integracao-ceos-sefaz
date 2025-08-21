package br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record PersonFilter(
        LocalDate startDate,
        LocalDate endDate,
        String cpf,
        String name,
        String rg,
        int page,
        String contact
) {
}