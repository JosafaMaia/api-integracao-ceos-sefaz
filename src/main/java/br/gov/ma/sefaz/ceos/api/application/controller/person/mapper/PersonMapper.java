package br.gov.ma.sefaz.ceos.api.application.controller.person.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PessoaRequest;
import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.PersonResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import br.gov.ma.sefaz.ceos.api.domain.entities.PessoaFiltro;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface PersonMapper {

  @Mapping(source = "startDate", target = "dataInicial")
  @Mapping(source = "endDate", target = "dataFinal")
  @Mapping(source = "name", target = "nome")
  @Mapping(source = "page", target = "pagina")
  PessoaFiltro pessoaRequestToPessoaFiltro(PessoaRequest pessoaRequest);

  @Mapping(source = "dadoPessoal.nome", target = "name")
  @Mapping(source = "dadoPessoal.cpf", target = "cpf")
  @Mapping(source = "dadoPessoal.municipio", target = "municipality")
  @Mapping(source = "dadoPessoal.uf", target = "uf")
  @Mapping(source = "dadoPessoal.rg", target = "rg")
  @Mapping(source = "dadoPessoal.dataNascimento", target = "birthDate")
  // Usa um método customizado para transformar a lista de objetos Origem em uma lista de Strings
  @Mapping(source = "origens", target = "origins", qualifiedByName = "mapOrigensToStringList")
  PersonResponse toResponse(Pessoa pessoa);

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
