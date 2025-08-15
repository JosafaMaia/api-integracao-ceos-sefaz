package br.gov.ma.sefaz.ceos.api.domain.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.PersonIntegrated;

public interface PersonIntegratedGateway {
    PersonIntegrated getPersonDataByCPF(PersonIntegrated person);
}
