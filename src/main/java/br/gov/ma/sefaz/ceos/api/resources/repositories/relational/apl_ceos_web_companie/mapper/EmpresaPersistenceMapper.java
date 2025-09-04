package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.Empresa;
import br.gov.ma.sefaz.ceos.api.domain.entities.EmpresaFiltro;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.PckCompanieConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.ResultSetPckCompanieConOutput;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmpresaPersistenceMapper {

  @Mapping(target = "cnpj", ignore = true)
  @Mapping(target = "name", ignore = true)
  @Mapping(target = "stateRegistration", ignore = true)
  @Mapping(target = "startDate", ignore = true)
  @Mapping(target = "endDate", ignore = true)
  @Mapping(target = "page", ignore = true)
  PckCompanieConInput companieFiltroToPckCompanieConInput(EmpresaFiltro companie);

  @Mapping(target = "dataInicio", ignore = true)
  @Mapping(target = "nomeFantasia", ignore = true)
  @Mapping(target = "origins", ignore = true)
  @Mapping(target = "stateRegistration", ignore = true)
  Empresa resultSetPckCompanieConOutputToCompanie(ResultSetPckCompanieConOutput resultSet);
}
