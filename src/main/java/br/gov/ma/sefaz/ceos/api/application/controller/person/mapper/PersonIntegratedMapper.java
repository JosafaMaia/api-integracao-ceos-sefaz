package br.gov.ma.sefaz.ceos.api.application.controller.person.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonIntegratedFilter;
import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.PersonIntegratedResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.PersonIntegrated;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.ResultSetAddress;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PersonIntegratedMapper {
    @Mapping(source = "cpf", target = "person.cpf")
    PersonIntegrated toDomain(PersonIntegratedFilter filter);

    PersonIntegratedResponse toResponse(PersonIntegrated personIntegrated);
}
