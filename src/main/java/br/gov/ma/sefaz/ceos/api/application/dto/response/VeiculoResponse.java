package br.gov.ma.sefaz.ceos.api.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record VeiculoResponse(
    @JsonProperty("type") String tipo,
    @JsonProperty("year") String ano,
    @JsonProperty("brandModel") String modelo,
    @JsonProperty("plate") String placa,
    @JsonProperty("previousPlate") String placaAnterior,
    @JsonProperty("renavam") String renavam,
    String chassi,
    @JsonProperty("startDate") String dataInicio,
    @JsonProperty("endDate") String dataFim) {}
