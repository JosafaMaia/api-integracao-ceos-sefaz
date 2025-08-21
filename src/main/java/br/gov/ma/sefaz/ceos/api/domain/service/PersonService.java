package br.gov.ma.sefaz.ceos.api.domain.service;

import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.exceptions.FiltroInvalidoException;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class PersonService {

  private final PersonGateway personGateway;

  public List<Person> searchPersonsByCpfOrRgOrName(Person person) {

    if (!StringUtils.hasText(person.cpf())
        && !StringUtils.hasText(person.name())
        && !StringUtils.hasText(person.rg())) {
      throw new FiltroInvalidoException(
          "É necessário fornecer ao menos um critério de busca: CPF, Nome ou RG.");
    }

    List<Person> foundPersons = personGateway.getPersonsByCNPJOrNameOrRG(person);

    if (CollectionUtils.isEmpty(foundPersons)) {
      return java.util.Collections.emptyList();
    }

    if (StringUtils.hasText(person.cpf()) || StringUtils.hasText(person.rg())) {
      Person aggregatedPerson = aggregatePersonData(foundPersons);
      return List.of(aggregatedPerson);
    }
    return foundPersons;
  }

  public Person searchPersonDataByCPF(Person person) {
    return personGateway.getPersonDataByCPF(person);
  }

  /**
   * Agrega uma lista de ocorrências de pessoa (de diferentes fontes) em uma única entidade Person.
   * A regra de negócio é usar os dados da primeira ocorrência que não seja da origem "IPVA" como a
   * fonte principal de dados e combinar todas as origens encontradas.
   *
   * @param persons A lista de pessoas retornada pelo gateway.
   * @return Uma única entidade Person consolidada.
   */
  private Person aggregatePersonData(List<Person> persons) {
    // Encontra a primeira pessoa que não é da origem "IPVA" para ser a base.
    // Se não encontrar, usa a primeira da lista como fallback.
    Person mainPersonData =
        persons.stream()
            .filter(p -> p.origins() != null && !p.origins().contains("IPVA"))
            .findFirst()
            .orElse(persons.get(0));

    // Coleta todas as origens únicas de todas as ocorrências.
    List<String> allOrigins =
        persons.stream().flatMap(p -> p.origins().stream()).distinct().collect(Collectors.toList());
    return Person.builder()
        .cpf(mainPersonData.cpf())
        .name(mainPersonData.name())
        .rg(mainPersonData.rg())
        .birthDate(mainPersonData.birthDate())
        .municipality(mainPersonData.municipality())
        .uf(mainPersonData.uf())
        .origins(allOrigins)
        .build();
  }
}
