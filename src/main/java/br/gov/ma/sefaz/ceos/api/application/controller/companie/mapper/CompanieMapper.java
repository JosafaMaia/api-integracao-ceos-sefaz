package br.gov.ma.sefaz.ceos.api.application.controller.companie.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import br.gov.ma.sefaz.ceos.api.application.controller.companie.dto.request.CompanieFilter;
import br.gov.ma.sefaz.ceos.api.application.controller.companie.dto.response.CompanieResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Companie;

@Mapper(componentModel = "spring")
public interface CompanieMapper {

	@Mapping(target = "name", ignore = true)
	@Mapping(target = "cnpj", ignore = true)
	@Mapping(target = "stateRegistration", ignore = true)
	@Mapping(target = "origins", ignore = true)
	Companie toDomain(CompanieFilter filtros);

	CompanieResponse toResponse(Companie person);
	
}
