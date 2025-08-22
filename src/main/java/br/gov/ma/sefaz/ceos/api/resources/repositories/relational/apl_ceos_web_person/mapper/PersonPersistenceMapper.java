package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonConOutput;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PersonPersistenceMapper {

  @Mapping(target = "startDate", ignore = true)
  @Mapping(target = "endDate", ignore = true)
  @Mapping(target = "page", ignore = true)
  PckPersonConInput personToPckPersonConInput(Person person);

  Person resultSetPckPersonConOutputToPerson(ResultSetPckPersonConOutput resultSet);
}
