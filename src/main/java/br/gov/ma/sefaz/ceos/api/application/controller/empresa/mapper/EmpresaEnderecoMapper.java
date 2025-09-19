package br.gov.ma.sefaz.ceos.api.application.controller.empresa.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.response.EnderecoEmpresaResponse;
import br.gov.ma.sefaz.ceos.api.application.dto.request.EnderecoRequest;
import br.gov.ma.sefaz.ceos.api.domain.entities.Empresa;
import br.gov.ma.sefaz.ceos.api.domain.entities.EnderecoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface EmpresaEnderecoMapper {

  @Mapping(source = "start_date", target = "dataInicial")
  @Mapping(source = "end_date", target = "dataFinal")
  @Mapping(source = "page", target = "pagina")
  @Mapping(source = "street", target = "logradouro")
  @Mapping(source = "number", target = "numero")
  @Mapping(source = "district", target = "bairro")
  @Mapping(source = "municipality", target = "municipio")
  @Mapping(source = "zip_code", target = "cep")
  EnderecoFiltro enderecoRequestToEnderecoFiltro(EnderecoRequest enderecoRequest);

  @Mapping(source = "dadoEmpresarial.nome", target = "name")
  @Mapping(source = "dadoEmpresarial.cnpj", target = "cnpj")
  @Mapping(source = "dadoEmpresarial.registroEstadual", target = "registroEstadual")
  @Mapping(source = "endereco.municipio", target = "municipality")
  @Mapping(source = "endereco.uf", target = "uf")
  @Mapping(source = "endereco.logradouro", target = "street")
  @Mapping(source = "endereco.numero", target = "number")
  @Mapping(source = "endereco.bairro", target = "district")
  @Mapping(source = "endereco.complemento", target = "complement")
  @Mapping(source = "endereco.pais", target = "country")
  @Mapping(source = "endereco.cep", target = "zipCode")
  @Mapping(source = "endereco.latitude", target = "latitude")
  @Mapping(source = "endereco.longitude", target = "longitude")
  @Mapping(source = "origens", target = "origin", qualifiedByName = "mapOrigensToStringList")
  EnderecoEmpresaResponse toResponse(Empresa empresa);

  @Named("mapOrigensToStringList")
  default List<String> mapOrigensToStringList(List<Origem> origens) {
    if (origens == null) {
      return Collections.emptyList();
    }
    return origens.stream().map(Origem::origem).collect(Collectors.toList());
  }
}
