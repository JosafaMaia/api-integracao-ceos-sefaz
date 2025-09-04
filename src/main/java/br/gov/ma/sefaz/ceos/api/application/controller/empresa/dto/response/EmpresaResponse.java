package br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import java.util.List;

public record EmpresaResponse(
    String name,
    String cnpj,
    String municipality,
    String uf,
    String fantasy_name,
    LocalDate start_date,
    String state_registration,
    @JsonProperty("origin") List<String> origins) {}
