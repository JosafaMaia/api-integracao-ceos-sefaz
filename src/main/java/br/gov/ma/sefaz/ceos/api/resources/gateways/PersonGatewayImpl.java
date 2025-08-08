package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.PersonRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.mapper.PersonPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.ResultSetPckPersonCon;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PersonGatewayImpl implements PersonGateway {

    private final PersonRepository personRepository;
    private final PersonPersistenceMapper personPersistenceMapper;

    @Override
    public List<Person> getPersonsByCNPJOrNameOrRG(Person person) {


        var input = personPersistenceMapper.personToPckPersonConInput(person);
        List<ResultSetPckPersonCon> results = personRepository.searchPersonsByCpfOrNameOrRg(input);

        if (results.isEmpty()) {
            return List.of();
        }

        var pckPersonConOutPutToPerson = personPersistenceMapper.resultSetToPckPersonConOutput(results);
        if (pckPersonConOutPutToPerson == null) {
            return List.of();
        }


        return List.of(personPersistenceMapper.pckPersonConOutPutToPerson(pckPersonConOutPutToPerson));
    }

}