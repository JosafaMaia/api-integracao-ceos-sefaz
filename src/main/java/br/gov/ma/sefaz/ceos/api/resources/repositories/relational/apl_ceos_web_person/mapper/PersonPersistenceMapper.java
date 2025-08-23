package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonConOutput;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PersonPersistenceMapper {
  PckPersonConInput personToPckPersonConInput(Person person);

  Person resultSetPckPersonConOutputToPerson(ResultSetPckPersonConOutput resultSet);
}
