package br.gov.ma.sefaz.ceos.api.application.controller.person.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PessoaRequest;
import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.PersonIntegratedResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PersonIntegratedMapper {

  Pessoa toDomain(PessoaRequest filter);

  PersonIntegratedResponse toResponse(Pessoa pessoa);
}
