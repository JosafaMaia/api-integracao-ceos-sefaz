package br.gov.ma.sefaz.ceos.api.domain.entities;

public record DadoPessoal(
    String dataAtualizacao,
    String cpf,
    String nome,
    String rg,
    String dataNascimento,
    String municipio,
    String uf) {}
