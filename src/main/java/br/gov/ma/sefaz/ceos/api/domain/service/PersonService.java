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
        // 1. Garante que a regra de negócio seja cumprida antes de prosseguir.
        // A validação é delegada para a própria entidade de domínio.
        person.validarCriteriosDeBusca();

        // 2. Se a validação for bem-sucedida, a chamada para a camada de dados é realizada.
        return personGateway.getPersonsByCNPJOrNameOrRG(person);
    }
}