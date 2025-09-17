package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.Contato;
import br.gov.ma.sefaz.ceos.api.domain.entities.DadoPessoal;
import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonContactCon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.util.DateMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",uses = {DateMapper.class})
public interface PessoaContatoPersistenceMapper {
  DadoPessoal resultSetPckPersonContactConToDadoPessoal(ResultSetPckPersonContactCon resultSet);

  Contato resultSetPckPersonContactConToContato(ResultSetPckPersonContactCon resultSet);

  Origem resultSetPckPersonContactConToOrigem(ResultSetPckPersonContactCon resultSet);
}
