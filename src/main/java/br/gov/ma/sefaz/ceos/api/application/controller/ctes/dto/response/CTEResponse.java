package br.gov.ma.sefaz.ceos.api.application.controller.ctes.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CTEResponse(
    @JsonProperty("access_key") String chaveAcesso,
    @JsonProperty("number") Long numero,
    @JsonProperty("issue_date") LocalDate dataEmissao,
    @JsonProperty("issuer_corporate_name") String razaoSocialEmissor,
    @JsonProperty("issuer_document") String documentoEmissor,
    @JsonProperty("issuer_municipality") String municipioEmissor,
    @JsonProperty("issuer_uf") String ufEmissor,
    @JsonProperty("operation_nature") String naturezaOperacao,
    @JsonProperty("total_value") BigDecimal valorTotal,
    @JsonProperty("recipient_corporate_name") String razaoSocialDestinatario,
    @JsonProperty("recipient_document") String documentoDestinatario,
    @JsonProperty("recipient_municipality") String municipioDestinatario,
    @JsonProperty("recipient_uf") String ufDestinatario,
    @JsonProperty("ip") String ip,
    @JsonProperty("port") Integer porta) {}
