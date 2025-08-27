package br.gov.ma.sefaz.ceos.api.application.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import lombok.Builder;

@Builder
public record EnderecoRequest(
    @JsonProperty("start_date") LocalDate dataInicial,
    @JsonProperty("end_date") LocalDate dataFinal,
    @JsonProperty("page") Integer pagina,
    @JsonProperty("street") String logradouro,
    @JsonProperty("number") String numero,
    @JsonProperty("district") String bairro,
    @JsonProperty("municipality") String municipio,
    @JsonProperty("uf") String uf,
    @JsonProperty("zipCode") String cep) {}
