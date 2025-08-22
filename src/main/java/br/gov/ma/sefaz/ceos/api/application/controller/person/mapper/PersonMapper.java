package br.gov.ma.sefaz.ceos.api.application.controller.person.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.PersonResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/** Mapper responsável pelas conversões entre DTOs da camada de API e entidades de domínio. */
@Mapper(componentModel = "spring")
public interface PersonMapper {

  @Mapping(target = "birthDate", ignore = true)
  @Mapping(target = "municipality", ignore = true)
  @Mapping(target = "uf", ignore = true)
  @Mapping(target = "origins", ignore = true)
  Person toDomain(PersonFilter request);

  PersonResponse toResponse(Person person);
}
