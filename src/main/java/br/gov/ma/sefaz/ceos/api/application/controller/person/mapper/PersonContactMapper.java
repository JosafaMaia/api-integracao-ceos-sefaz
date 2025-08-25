package br.gov.ma.sefaz.ceos.api.application.controller.person.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.ContactPersonResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import org.mapstruct.Mapper;

/**
 * Mapper responsável pelas conversões entre DTOs da camada de API e a entidade de domínio Contact.
 */
@Mapper(componentModel = "spring")
public interface PersonContactMapper {

  ContactPersonResponse toResponse(Pessoa pessoa);
}
