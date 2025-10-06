package br.gov.ma.sefaz.ceos.api.application.controller.instituicoes.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public record NFERequest(
    String access_key,
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy") LocalDate start_date,
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy") LocalDate end_date,
    String issuer_document,
    String ip,
    Integer port) {}
