package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.DadoEmpresarial;
import br.gov.ma.sefaz.ceos.api.domain.entities.EmpresaFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.PckCompanieConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.ResultSetPckCompanieConOutput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.util.DateMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",uses = {DateMapper.class})
public interface EmpresaPersistenceMapper {

  PckCompanieConInput toPckCompanieConInput(EmpresaFiltro companie);

  DadoEmpresarial resultSetPckCompanieConOutputToCompanie(ResultSetPckCompanieConOutput resultSet);

  Origem toOrigem(ResultSetPckCompanieConOutput result);
}
