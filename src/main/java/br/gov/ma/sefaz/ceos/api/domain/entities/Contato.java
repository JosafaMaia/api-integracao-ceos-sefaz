package br.gov.ma.sefaz.ceos.api.domain.entities;

public record Contato(
    String createdAt, String updatedAt, String value, String phone, String email) {}
