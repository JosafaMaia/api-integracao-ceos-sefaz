package br.gov.ma.sefaz.ceos.api.application.controller.nfes.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

public record ProdutoNFEResponse(
    @JsonProperty("number") Integer numeroItem,
    @JsonProperty("code") String codigo,
    @JsonProperty("description") String descricao,
    @JsonProperty("ncm") String ncm,
    @JsonProperty("cfop") Integer cfop,
    @JsonProperty("measurement_unit") String unidadeMedida,
    @JsonProperty("quantity") BigDecimal quantidade,
    @JsonProperty("total_value") BigDecimal valorTotal) {}
