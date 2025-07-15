package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.PersonRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.mapper.PersonPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PersonGatewayImpl implements PersonGateway {

    private final PersonRepository personRepository;
    private final PersonPersistenceMapper personPersistenceMapper;

    @Override
    public List<Person> findWithFilters(PersonFilter filter) {
        // AQUI virá a lógica real para buscar no banco de dados.
        // Por enquanto, vamos manter o placeholder para o código compilar.
        // Exemplo de como seria com um repositório e mapper:
        // var personEntities = personRepository.findAll(); // Exemplo
        // return personEntities.stream()
        //        .map(personPersistenceMapper::toDomain)
        //        .toList();

        System.out.println("Buscando no banco de dados com os filtros: " + filter);
        return List.of();
    }
}