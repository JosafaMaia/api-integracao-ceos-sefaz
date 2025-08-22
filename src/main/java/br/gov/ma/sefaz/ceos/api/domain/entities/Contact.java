package br.gov.ma.sefaz.ceos.api.domain.entities;

public record Contact(
        String createdAt,
        String updatedAt,
        String value,
        String phone,
        String email
) {
}
