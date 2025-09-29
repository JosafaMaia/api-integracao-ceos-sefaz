package br.gov.ma.sefaz.ceos.api.application.controller.instituicoes.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.instituicoes.dto.request.InstituicaoRequest;
import br.gov.ma.sefaz.ceos.api.application.controller.instituicoes.dto.response.InstituicaoResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Instituicao;
import br.gov.ma.sefaz.ceos.api.domain.entities.InstituicaoFiltro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InstituicaoMapper {

  @Mapping(source = "request.uf", target = "uf")
  @Mapping(source = "request.municipality", target = "municipio")
  @Mapping(source = "request.name", target = "nome")
  @Mapping(source = "request.cnpj", target = "cnpj")
  @Mapping(source = "page", target = "pagina")
  InstituicaoFiltro toFiltro(InstituicaoRequest request, Integer page);

  @Mapping(source = "nome", target = "name")
  @Mapping(source = "cnpj", target = "cnpj")
  @Mapping(source = "codigoNaturezaJuridica", target = "legal_nature_code")
  @Mapping(source = "municipio", target = "municipality")
  @Mapping(source = "uf", target = "uf")
  InstituicaoResponse toResponse(Instituicao instituicao);
}
