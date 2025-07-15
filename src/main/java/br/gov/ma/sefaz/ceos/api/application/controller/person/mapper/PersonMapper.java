package br.gov.ma.sefaz.ceos.api.application.controller.person.mapper;


import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.PersonResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface PersonMapper {


    @Mapping(target = "id", ignore = true)
    Person toDomain(PersonFilter request);

    PersonResponse toResponse(Person person);


}
