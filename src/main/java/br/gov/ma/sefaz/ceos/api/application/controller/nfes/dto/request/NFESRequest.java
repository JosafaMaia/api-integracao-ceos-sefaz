package br.gov.ma.sefaz.ceos.api.application.controller.nfes.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public record NFESRequest(
    String access_key,
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy") LocalDate start_date,
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy") LocalDate end_date,
    String issuer_document,
    String recipient_document,
    String ip,
    Integer port) {}
