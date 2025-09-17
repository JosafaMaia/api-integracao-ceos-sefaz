package br.gov.ma.sefaz.ceos.api.domain.entities;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record PessoaFiltro(
    Integer pagina,
    LocalDate dataInicial,
    LocalDate dataFinal,
    String cpf,
    String rg,
    String nome) {}
