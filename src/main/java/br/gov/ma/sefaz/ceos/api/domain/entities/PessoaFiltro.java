package br.gov.ma.sefaz.ceos.api.domain.entities;

public record PessoaFiltro(
    Integer pagina, String dataInicial, String dataFinal, String cpf, String rg, String nome) {}
