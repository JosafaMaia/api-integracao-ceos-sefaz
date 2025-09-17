package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.Empresa;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.ResultSetPckEmpresaDet;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.util.DateMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {DateMapper.class})
public interface EmpresaIntegradaPersistenceMapper {
  Empresa toDomain(ResultSetPckEmpresaDet resultSet);
}
