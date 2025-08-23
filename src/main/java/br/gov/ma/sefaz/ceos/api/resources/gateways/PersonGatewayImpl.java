package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.PersonRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.PersonIntegratedPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.PersonPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonConOutput;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PersonGatewayImpl implements PersonGateway {

  private final PersonRepository personRepository;
  private final PersonPersistenceMapper personPersistenceMapper;
  private final PersonIntegratedPersistenceMapper personIntegratedPersistenceMapper;

  @Override
  public List<Person> getPersonsByCNPJOrNameOrRG(Person person) {

    var pckPersonConInput = personPersistenceMapper.personToPckPersonConInput(person);

    List<ResultSetPckPersonConOutput> results =
        personRepository.searchPersonsByCpfOrNameOrRg(pckPersonConInput);

    if (results == null) {
      return java.util.Collections.emptyList();
    }

    List<Person> persons = new ArrayList<>();

    for (ResultSetPckPersonConOutput result : results) {
      persons.add(personPersistenceMapper.resultSetPckPersonConOutputToPerson(result));
    }

    return persons;
  }

  @Override
  public Person getPersonDataByCPF(Person person) {

    var pckPersonDetInput = personIntegratedPersistenceMapper.personToPckPersonDetInput(person);

    var resultSetPckPersonDet = personRepository.searchPersonByCpf(pckPersonDetInput);

    if (resultSetPckPersonDet == null) {
      return null;
    }

    var personIntegrated =
        personIntegratedPersistenceMapper.resultSetPckPersonDetToPersonIntegrated(
            resultSetPckPersonDet);

    if (personIntegrated == null) {
      return null;
    }

    return null;
  }
}
