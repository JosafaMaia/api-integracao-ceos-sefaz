package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.util.List;

public record PersonIntegrated(
    List<Address> addressList,
    List<Veiculo> veiculos,
    List<Contact> contact,
    String origin,
    String originDescription) {}
