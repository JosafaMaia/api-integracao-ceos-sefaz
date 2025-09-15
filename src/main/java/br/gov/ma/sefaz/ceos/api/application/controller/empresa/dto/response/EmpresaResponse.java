package br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import java.util.List;

public record EmpresaResponse(
    String name,
    String cnpj,
    String municipality,
    String uf,
    @JsonProperty("fantasy_name") String fantasyName,
    @JsonProperty("start_date") LocalDate startDate,
    @JsonProperty("origin") List<String> origins) {}
