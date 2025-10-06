package br.gov.ma.sefaz.ceos.api.application.controller.instituicoes.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDate;

public record NfeResponse(
    @JsonProperty("access_key") String chaveAcesso,
    @JsonProperty("number") Long numero,
    @JsonProperty("serie") String serie,
    @JsonProperty("issue_date") LocalDate dataEmissao,
    @JsonProperty("issuer_corporate_name") String emitenteRazaoSocial,
    @JsonProperty("issuer_document") String emitenteDocumento,
    @JsonProperty("issuer_municipality") String emitenteMunicipio,
    @JsonProperty("issuer_uf") String emitenteUf,
    @JsonProperty("operation_type") Integer tipoOperacao,
    @JsonProperty("operation_nature") String naturezaOperacao,
    @JsonProperty("total_value") BigDecimal valorTotal,
    @JsonProperty("recipient_corporate_name") String destinatarioRazaoSocial,
    @JsonProperty("recipient_document") String destinatarioDocumento,
    @JsonProperty("recipient_municipality") String destinatarioMunicipio,
    @JsonProperty("recipient_uf") String destinatarioUf,
    String ip,
    Integer port) {}
