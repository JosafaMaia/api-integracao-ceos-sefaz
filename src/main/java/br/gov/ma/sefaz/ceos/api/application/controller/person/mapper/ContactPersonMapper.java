package br.gov.ma.sefaz.ceos.api.application.controller.person.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.ContactPersonResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Contato;
import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ContactPersonMapper {
  @Mapping(source = "dadoPessoal.nome", target = "name")
  @Mapping(source = "dadoPessoal.cpf", target = "cpf")
  @Mapping(source = "dadoPessoal.municipio", target = "municipality")
  @Mapping(source = "dadoPessoal.uf", target = "uf")
  @Mapping(source = "origens", target = "origins", qualifiedByName = "mapOrigensToStringList")
  @Mapping(source = "contatos", target = "email", qualifiedByName = "getEmail")
  @Mapping(source = "contatos", target = "phone", qualifiedByName = "getTelefone")
  ContactPersonResponse toResponse(Pessoa pessoa);

  @Named("mapOrigensToStringList")
  default List<String> mapOrigensToStringList(List<Origem> origens) {
    if (origens == null) {
      return Collections.emptyList();
    }
    return origens.stream().map(Origem::origem).collect(Collectors.toList());
  }

  @Named("getEmail")
  default String getEmail(List<Contato> contatos) {
    if (contatos == null || contatos.isEmpty()) {
      return null;
    }
    return contatos.get(0).email();
  }

  @Named("getTelefone")
  default String getTelefone(List<Contato> contatos) {
    if (contatos == null || contatos.isEmpty()) {
      return null;
    }
    return contatos.get(0).telefone();
  }
}
