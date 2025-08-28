package br.gov.ma.sefaz.ceos.api.application.controller.companie.dto.response;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CompanieResponse(
		String name,
		String cnpj, 
	    String municipality,
	    String uf,
	    String fantasy_name,
	    LocalDate start_date,
		String state_registration,
		@JsonProperty("origin") List<String> origins) {
}
