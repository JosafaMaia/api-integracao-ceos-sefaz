package br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response;

import br.gov.ma.sefaz.ceos.api.domain.entities.*;

import java.util.List;

public record PersonIntegratedResponse(
    List<Address> addressList,
    List<Vehicle> vehicleList,
    Contact contact,
    Person person,
    String origin,
    String originDescription
) {
}
