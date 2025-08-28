package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import br.gov.ma.sefaz.ceos.api.domain.entities.Companie;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.PckCompanieConInput;

@Mapper(componentModel = "spring")
public interface CompaniePersistenceMapper {

	@Mapping(target = "startDate", ignore = true)
	@Mapping(target = "endDate", ignore = true)
	@Mapping(target = "page", ignore = true)
	PckCompanieConInput companieToPckCompanieConInput(Companie companie);

}
