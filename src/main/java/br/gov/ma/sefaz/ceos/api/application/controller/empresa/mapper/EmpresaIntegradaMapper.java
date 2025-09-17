package br.gov.ma.sefaz.ceos.api.application.controller.empresa.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.empresa.dto.response.EmpresaIntegradaResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Empresa;
import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface EmpresaIntegradaMapper {
  @Mapping(source = "enderecos", target = "addresses")
  @Mapping(source = "veiculos", target = "vehicles")
  @Mapping(source = "contatos", target = "contacts")
  @Mapping(source = "dadoEmpresarial", target = "corporate_data")
  @Mapping(source = "origens", target = "origin", qualifiedByName = "getNomeDaPrimeiraOrigem")
  @Mapping(
      source = "origens",
      target = "originDescription",
      qualifiedByName = "getDescricaoDaPrimeiraOrigem")
  EmpresaIntegradaResponse toResponse(Empresa empresa);

  @Named("getNomeDaPrimeiraOrigem")
  default String getNomeDaPrimeiraOrigem(List<Origem> origens) {
    if (origens == null || origens.isEmpty()) {
      return null;
    }
    return origens.get(0).origem();
  }

  @Named("getDescricaoDaPrimeiraOrigem")
  default String getDescricaoDaPrimeiraOrigem(List<Origem> origens) {
    if (origens == null || origens.isEmpty()) {
      return null;
    }
    return origens.get(0).descricao();
  }
}
