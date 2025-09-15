package br.gov.ma.sefaz.ceos.api.application.controller.empresa.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.request.EmpresaRequest;
import br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.response.EmpresaResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Empresa;
import br.gov.ma.sefaz.ceos.api.domain.entities.EmpresaFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface EmpresaMapper {

  @Mapping(source = "start_date", target = "dataInicial")
  @Mapping(source = "end_date", target = "dataFinal")
  @Mapping(source = "name", target = "nome")
  @Mapping(source = "page", target = "pagina")
  @Mapping(source = "state_registration", target = "registroEstadual")
  EmpresaFiltro toEmpresaFiltro(EmpresaRequest empresaRequest);

  @Mapping(source = "dadoEmpresarial.nome", target = "name")
  @Mapping(source = "dadoEmpresarial.cnpj", target = "cnpj")
  @Mapping(source = "dadoEmpresarial.municipio", target = "municipality")
  @Mapping(source = "dadoEmpresarial.uf", target = "uf")
  @Mapping(source = "dadoEmpresarial.nomeFantasia", target = "fantasyName")
  @Mapping(source = "dadoEmpresarial.dataCadastro", target = "startDate")
  @Mapping(source = "origens", target = "origins", qualifiedByName = "mapOrigensToStringList")
  EmpresaResponse toResponse(Empresa empresa);

  /**
   * Método customizado para o MapStruct que converte uma List<Origem> em uma List<String>.
   *
   * @param origens A lista de objetos Origem do domínio.
   * @return Uma lista contendo apenas a string de cada origem.
   */
  @Named("mapOrigensToStringList")
  default List<String> mapOrigensToStringList(List<Origem> origens) {
    if (origens == null) {
      return Collections.emptyList();
    }
    return origens.stream().map(Origem::origem).collect(Collectors.toList());
  }
}
