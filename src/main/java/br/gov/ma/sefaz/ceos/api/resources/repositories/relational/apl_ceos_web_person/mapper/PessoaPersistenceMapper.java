package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.DadoPessoal;
import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import br.gov.ma.sefaz.ceos.api.domain.entities.PessoaFiltro;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonConOutput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.util.DateMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",uses = {DateMapper.class})
public interface PessoaPersistenceMapper {
  PckPersonConInput pessoaFiltroToPckPersonConInput(PessoaFiltro pessoaFiltro);

  DadoPessoal resultSetPckPersonConOutputToDadoPessoal(ResultSetPckPersonConOutput resultSet);

  Origem resultSetPckPersonContactConToOrigem(ResultSetPckPersonConOutput resultSet);
}
