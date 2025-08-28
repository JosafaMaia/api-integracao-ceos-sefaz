package br.gov.ma.sefaz.ceos.api.application.dto.request;

import java.time.LocalDate;
import lombok.Builder;

@Builder
public record EnderecoRequest(
    LocalDate start_date,
    LocalDate end_date,
    Integer page,
    String street,
    String number,
    String district,
    String municipality,
    String uf,
    String zip_code) {}
