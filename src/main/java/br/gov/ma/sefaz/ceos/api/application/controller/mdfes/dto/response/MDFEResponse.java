package br.gov.ma.sefaz.ceos.api.application.controller.mdfes.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public record MDFEResponse(
    String access_key,
    Long number,
    Integer serie,
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd") LocalDate issue_date,
    String issuer_corporate_name,
    String issuer_document,
    String issuer_municipality,
    String ip,
    Integer port) {}
