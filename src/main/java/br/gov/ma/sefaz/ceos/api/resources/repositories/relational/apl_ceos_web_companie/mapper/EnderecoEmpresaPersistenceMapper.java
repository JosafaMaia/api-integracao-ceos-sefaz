package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.DadoEmpresarial;
import br.gov.ma.sefaz.ceos.api.domain.entities.Endereco;
import br.gov.ma.sefaz.ceos.api.domain.entities.EnderecoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.PckEnderecoEmpresaConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.ResultSetPckEnderecoEmpresaConOutPut;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.util.DateMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(
    componentModel = "spring",
    uses = {DateMapper.class})
public interface EnderecoEmpresaPersistenceMapper {

  PckEnderecoEmpresaConInput enderecoFiltroToPckEnderecoEmpresaConInput(
      EnderecoFiltro enderecoFiltro);

  @Mapping(source = "razaoSocial", target = "nome")
  DadoEmpresarial resultSetToDadoEmpresarial(ResultSetPckEnderecoEmpresaConOutPut result);

  Endereco resultSetToEndereco(ResultSetPckEnderecoEmpresaConOutPut result);

  Origem resultSetToOrigem(ResultSetPckEnderecoEmpresaConOutPut result);
}
