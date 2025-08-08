package br.gov.ma.sefaz.ceos.api.domain.service;


import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonService {


    private final PersonGateway personGateway;


    public List<Person> searchPersonsByCNPJOrNameOrRG(Person person) {
        return personGateway.getPersonsByCNPJOrNameOrRG(person);
    }
}