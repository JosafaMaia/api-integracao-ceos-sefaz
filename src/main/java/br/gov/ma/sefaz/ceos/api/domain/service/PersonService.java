package br.gov.ma.sefaz.ceos.api.domain.service;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.entities.PersonIntegrated;
import br.gov.ma.sefaz.ceos.api.domain.exceptions.FiltroInvalidoException;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PersonService {
    private final PersonGateway personGateway;

    public List<Person> searchPersonsByFilter(PersonFilter filter) {

        // 1. Validação da regra de negócio (pré-condição do caso de uso)
        if (!StringUtils.hasText(filter.cpf()) && !StringUtils.hasText(filter.name()) && !StringUtils.hasText(filter.rg())) {
            throw new FiltroInvalidoException("É necessário fornecer ao menos um critério de busca: CPF, Nome ou RG.");
        }

        // 2. Converte o DTO de filtro para a entidade de domínio que representa os critérios de busca.
        var person = Person.fromFilter(filter);

        // 3. Chama o gateway para executar a busca e obter a lista de ocorrências.
        List<Person> foundPersons = personGateway.getPersonsByCNPJOrNameOrRG(person);

        // 4. Se a busca não retornou resultados, retorna uma lista vazia.
        if (CollectionUtils.isEmpty(foundPersons)) {
            return java.util.Collections.emptyList();
        }

        if (StringUtils.hasText(filter.cpf()) || StringUtils.hasText(filter.rg())) {
            Person aggregatedPerson = aggregatePersonData(foundPersons);
            return List.of(aggregatedPerson);
        }
        return foundPersons;

    }

    public PersonIntegrated searchPersonDataByCPF(PersonIntegrated person) {
        return personGateway.getPersonDataByCPF(person);
    }

    /**
     * Agrega uma lista de ocorrências de pessoa (de diferentes fontes) em uma única entidade Person.
     * A regra de negócio é usar os dados da primeira ocorrência que não seja da origem "IPVA"
     * como a fonte principal de dados e combinar todas as origens encontradas.
     *
     * @param persons A lista de pessoas retornada pelo gateway.
     * @return Uma única entidade Person consolidada.
     */
    private Person aggregatePersonData(List<Person> persons) {
        // Encontra a primeira pessoa que não é da origem "IPVA" para ser a base.
        // Se não encontrar, usa a primeira da lista como fallback.
        Person mainPersonData = persons.stream()
                .filter(p -> p.origin() != null && !p.origin().contains("IPVA"))
                .findFirst()
                .orElse(persons.get(0));

        // Coleta todas as origens únicas de todas as ocorrências.
        List<String> allOrigins = persons.stream()
                .flatMap(p -> p.origin().stream())
                .distinct()
                .collect(Collectors.toList());

        // Retorna uma nova pessoa com os dados da principal e todas as origens agregadas.
        return new Person(
                mainPersonData.cpf(), mainPersonData.name(), mainPersonData.rg(),
                mainPersonData.birthDate(), mainPersonData.municipality(), mainPersonData.uf(),
                allOrigins
        );
    }
}