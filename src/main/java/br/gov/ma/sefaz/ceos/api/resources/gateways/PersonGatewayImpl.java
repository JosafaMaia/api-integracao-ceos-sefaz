package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.PersonRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.PersonIntegratedPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.PersonPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonConOutput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonDet;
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
    var input = personIntegratedPersistenceMapper.personToPckPersonDetInput(person);

    ResultSetPckPersonDet retorno = personRepository.searchPersonByCpf(input);

    if (retorno == null) {
      return null;
    }

    var pckPersonDetOutput =
        personIntegratedPersistenceMapper.resultSetToPckPersonDetOutput(retorno);

    if (pckPersonDetOutput == null) {
      return null;
    }

    return personIntegratedPersistenceMapper.pckPersonDetOutputToPerson(pckPersonDetOutput);
  }
}
