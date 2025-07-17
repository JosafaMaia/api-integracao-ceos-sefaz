package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.PersonRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.mapper.PersonPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.tables.PersonEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PersonGatewayImpl implements PersonGateway {

    private final PersonRepository personRepository;
    private final PersonPersistenceMapper personPersistenceMapper;

    @Override
    public List<Person> findWithFilters(PersonFilter filter) {
        // --- INÍCIO DO CÓDIGO MOCKADO ---
        // A busca real no banco de dados foi comentada para fins de teste.
        // Lembre-se de remover este bloco e descomentar o original quando for conectar ao banco.
        // var specification = PersonSpecification.comFiltro(filter);
        // List<PersonEntity> personEntities = personRepository.findAll(specification);

        // Retorna uma lista de dados fixos (mock)
        List<PersonEntity> personEntities = List.of(
                new PersonEntity(1L, "111.111.111-11", "João da Silva (Mock)", "1111111", "01/01/1991"),
                new PersonEntity(2L, "222.222.222-22", "Maria Oliveira (Mock)", "2222222", "02/01/1991")
        );
        // --- FIM DO CÓDIGO MOCKADO ---

        return personEntities.stream()
                .map(personPersistenceMapper::toDomain)
                .collect(Collectors.toList());
    }
}