package br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.request;

import java.time.LocalDate;

public record EmpresaRequest(
    String name,
    String cnpj,
    String state_registration,
    LocalDate start_date,
    LocalDate end_date,
    int page) {}
