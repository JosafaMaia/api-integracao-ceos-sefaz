package br.gov.ma.sefaz.ceos.api.application.controller.nfes.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDate;

public record NFESResponse(
    @JsonProperty("access_key") String accessKey,
    Long number,
    String serie,
    @JsonProperty("issue_date") LocalDate issueDate,
    @JsonProperty("issuer_corporate_name") String issuerCorporateName,
    @JsonProperty("issuer_document") String issuerDocument,
    @JsonProperty("issuer_municipality") String issuerMunicipality,
    @JsonProperty("issuer_uf") String issuerUf,
    @JsonProperty("operation_type") Integer operationType,
    @JsonProperty("operation_nature") String operationNature,
    @JsonProperty("total_value") BigDecimal totalValue,
    @JsonProperty("recipient_corporate_name") String recipientCorporateName,
    @JsonProperty("recipient_document") String recipientDocument,
    @JsonProperty("recipient_municipality") String recipientMunicipality,
    @JsonProperty("recipient_uf") String recipientUf,
    String ip,
    Integer port) {}
