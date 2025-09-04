package br.gov.ma.sefaz.ceos.api.application.controller.empresa.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.request.EmpresaRequest;
import br.gov.ma.sefaz.ceos.api.domain.entities.Empresa;
import br.gov.ma.sefaz.ceos.api.domain.entities.EmpresaFiltro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmpresaMapper {

  @Mapping(target = "name", ignore = true)
  @Mapping(target = "cnpj", ignore = true)
  @Mapping(target = "stateRegistration", ignore = true)
  @Mapping(target = "origins", ignore = true)
  Empresa toDomain(EmpresaRequest filtros);

  @Mapping(target = "pagina", ignore = true)
  @Mapping(target = "dataInicial", ignore = true)
  @Mapping(target = "dataFinal", ignore = true)
  @Mapping(target = "cpf", ignore = true)
  @Mapping(target = "rg", ignore = true)
  @Mapping(target = "nome", ignore = true)
  EmpresaFiltro companieRequestToCompanieFiltro(EmpresaRequest filtros);
}
