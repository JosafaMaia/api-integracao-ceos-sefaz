package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.DadoPessoal;
import br.gov.ma.sefaz.ceos.api.domain.entities.Endereco;
import br.gov.ma.sefaz.ceos.api.domain.entities.EnderecoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckEnderecoPessoaConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckEnderecoPessoaConOutPut;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.util.DateMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",uses = {DateMapper.class})
public interface EnderecoPessoaPersistenceMapper {

  PckEnderecoPessoaConInput enderecoFiltroToPckEnderecoPessoaConInput(
      EnderecoFiltro enderecoFiltro);

  DadoPessoal resultSetToDadoPessoal(ResultSetPckEnderecoPessoaConOutPut result);

  Endereco resultSetToEndereco(ResultSetPckEnderecoPessoaConOutPut result);

  Origem resultSetToOrigem(ResultSetPckEnderecoPessoaConOutPut result);
}
