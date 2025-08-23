package br.gov.ma.sefaz.ceos.api.application.controller.person.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.PersonResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PersonMapper {

  Person toDomain(PersonFilter request);

  PersonResponse toResponse(Person person);
}
