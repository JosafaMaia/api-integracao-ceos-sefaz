package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.tables.PersonEntity;
import org.mapstruct.Mapper;

/**
 * Mapper responsável pela conversão entre o modelo de domínio Person e a
 * entidade de persistência PersonEntity.
 * Esta interface pertence à camada de infraestrutura.
 */
@Mapper(componentModel = "spring")
public interface PersonPersistenceMapper {

    PersonEntity toEntity(Person person);

    Person toDomain(PersonEntity entity);
}