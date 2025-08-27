package br.gov.ma.sefaz.ceos.api.domain.entities;

public record Contato(
    String dataCriacao, String dataAtualizacao, String value, String telefone, String email) {}
