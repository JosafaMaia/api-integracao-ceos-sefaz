package br.gov.ma.sefaz.ceos.api.application.controller.companie.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import br.gov.ma.sefaz.ceos.api.application.controller.companie.dto.request.CompanieRequest;
import br.gov.ma.sefaz.ceos.api.domain.entities.Companie;
import br.gov.ma.sefaz.ceos.api.domain.entities.CompanieFiltro;

@Mapper(componentModel = "spring")
public interface CompanieMapper {

	@Mapping(target = "name", ignore = true)
	@Mapping(target = "cnpj", ignore = true)
	@Mapping(target = "stateRegistration", ignore = true)
	@Mapping(target = "origins", ignore = true)
	Companie toDomain(CompanieRequest filtros);
	
	@Mapping(target = "pagina", ignore = true)
	@Mapping(target = "dataInicial", ignore = true)
	@Mapping(target = "dataFinal", ignore = true)
	@Mapping(target = "cpf", ignore = true)
	@Mapping(target = "rg", ignore = true)
	@Mapping(target = "nome", ignore = true)
	CompanieFiltro companieRequestToCompanieFiltro(CompanieRequest filtros);
	
}
