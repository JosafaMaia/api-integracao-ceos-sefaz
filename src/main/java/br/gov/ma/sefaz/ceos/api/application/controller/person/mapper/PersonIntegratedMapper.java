package br.gov.ma.sefaz.ceos.api.application.controller.person.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.PersonIntegratedResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.entities.PersonIntegrated;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PersonIntegratedMapper {

    Person toDomain(PersonFilter filter);

    PersonIntegratedResponse toResponse(PersonIntegrated personIntegrated);
}
