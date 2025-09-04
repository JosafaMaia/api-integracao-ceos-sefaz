package br.gov.ma.sefaz.ceos.api.application.controller.pessoa.dto.request;

import java.time.LocalDate;
import lombok.Builder;

@Builder
public record PessoaRequest(
    LocalDate startDate, LocalDate endDate, String cpf, String name, String rg, Integer page) {}
