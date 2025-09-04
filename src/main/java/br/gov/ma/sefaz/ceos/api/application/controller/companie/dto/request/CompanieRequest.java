package br.gov.ma.sefaz.ceos.api.application.controller.companie.dto.request;

import java.time.LocalDate;

public record CompanieRequest(
		String name, String cnpj, String state_registration, LocalDate startDate, LocalDate endDate, int page
		) {
}
