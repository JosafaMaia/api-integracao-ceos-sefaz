package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.DadoPessoal;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import br.gov.ma.sefaz.ceos.api.domain.entities.PessoaFiltro;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonConOutput;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PersonPersistenceMapper {
  PckPersonConInput pessoaFiltroToPckPersonConInput(PessoaFiltro pessoaFiltro);

  DadoPessoal resultSetPckPersonConOutputToDadoPessoal(ResultSetPckPersonConOutput resultSet);

  Pessoa resultSetPckPersonConOutputToPerson(ResultSetPckPersonConOutput resultSet);
}
