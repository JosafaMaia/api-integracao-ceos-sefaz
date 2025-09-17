package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.Contato;
import br.gov.ma.sefaz.ceos.api.domain.entities.DadoEmpresarial;
import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.ResultSetPckCompanyContactCon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.util.DateMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(
    componentModel = "spring",
    uses = {DateMapper.class})
public interface EmpresaContatoPersistenceMapper {

  @Mapping(source = "razaoSocial", target = "nome")
  DadoEmpresarial resultSetPckCompanyContactConToDadoEmpresarial(
      ResultSetPckCompanyContactCon resultSet);

  Contato resultSetPckCompanyContactConToContato(ResultSetPckCompanyContactCon resultSet);

  Origem resultSetPckCompanyContactConToOrigem(ResultSetPckCompanyContactCon resultSet);
}
