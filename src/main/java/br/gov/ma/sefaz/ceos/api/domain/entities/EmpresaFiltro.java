package br.gov.ma.sefaz.ceos.api.domain.entities;

public record EmpresaFiltro(
    Integer pagina, String dataInicial, String dataFinal, String cpf, String rg, String nome) {}
