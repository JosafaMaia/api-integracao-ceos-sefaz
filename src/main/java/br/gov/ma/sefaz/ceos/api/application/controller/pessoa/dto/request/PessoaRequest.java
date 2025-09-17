package br.gov.ma.sefaz.ceos.api.application.controller.pessoa.dto.request;

import java.time.LocalDate;
import lombok.Builder;

@Builder
public record PessoaRequest(
    LocalDate start_date, LocalDate end_date, String cpf, String name, String rg, Integer page) {}
