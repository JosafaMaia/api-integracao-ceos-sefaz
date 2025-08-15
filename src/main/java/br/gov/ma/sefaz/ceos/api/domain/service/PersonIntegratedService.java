package br.gov.ma.sefaz.ceos.api.domain.service;

import br.gov.ma.sefaz.ceos.api.domain.entities.PersonIntegrated;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonIntegratedGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonIntegratedService {
    private final PersonIntegratedGateway personIntegratedGateway;

    public PersonIntegrated searchPersonDataByCPF(PersonIntegrated person) {
        return personIntegratedGateway.getPersonDataByCPF(person);
    }
}
