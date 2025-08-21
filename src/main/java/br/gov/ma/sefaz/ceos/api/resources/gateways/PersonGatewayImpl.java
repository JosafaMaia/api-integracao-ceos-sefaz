package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.entities.PersonIntegrated;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.PersonRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.PersonIntegratedPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.PersonPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonConOutput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonDet;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PersonGatewayImpl implements PersonGateway {

    private final PersonRepository personRepository;
    private final PersonPersistenceMapper personPersistenceMapper;
    private final PersonIntegratedPersistenceMapper personIntegratedPersistenceMapper;

    @Override
    public List<Person> getPersonsByCNPJOrNameOrRG(Person person) {
        var input = personPersistenceMapper.personToPckPersonConInput(person);
        List<ResultSetPckPersonConOutput> results = personRepository.searchPersonsByCpfOrNameOrRg(input);
        return personPersistenceMapper.toDomain(results);
    }

    @Override
    public PersonIntegrated getPersonDataByCPF(PersonIntegrated person) {
        var input = personIntegratedPersistenceMapper.personToPckPersonDetInput(person);

        ResultSetPckPersonDet retorno = personRepository.searchPersonByCpf(input);

        if (retorno == null) {
            return null;
        }

        var pckPersonDetOutput = personIntegratedPersistenceMapper.resultSetToPckPersonDetOutput(retorno);

        if (pckPersonDetOutput == null) {
            return null;
        }

        return personIntegratedPersistenceMapper.pckPersonDetOutputToPersonIntegrated(pckPersonDetOutput);
    }
}