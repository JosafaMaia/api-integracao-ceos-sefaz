package br.gov.ma.sefaz.ceos.api.domain.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.entities.PersonIntegrated;

import java.util.List;

public interface PersonGateway {
    List<Person> getPersonsByCNPJOrNameOrRG(Person person);

    PersonIntegrated getPersonDataByCPF(PersonIntegrated person);
}
