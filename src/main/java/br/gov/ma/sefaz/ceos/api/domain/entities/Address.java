package br.gov.ma.sefaz.ceos.api.domain.entities;

public record Address(
        String createdAt,
        String updatedAt,
        String street,
        String number,
        String district,
        String complement,
        String municipality,
        String uf,
        String zipCode
) {
}
