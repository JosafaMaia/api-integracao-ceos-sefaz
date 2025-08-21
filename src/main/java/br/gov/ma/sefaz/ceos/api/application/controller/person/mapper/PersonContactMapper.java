package br.gov.ma.sefaz.ceos.api.application.controller.person.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.ContactPersonResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import org.mapstruct.Mapper;

/**
 * Mapper responsável pelas conversões entre DTOs da camada de API e a entidade de domínio Contact.
 */
@Mapper(componentModel = "spring")
public interface PersonContactMapper {

    Person toDomain(PersonFilter filter);

    default ContactPersonResponse toResponse(Person person) {
        if (person == null) {
            return null;
        }
        return new ContactPersonResponse(
                person.name(),
                person.cpf(),
                person.municipality(),
                person.uf(),
                person.contact().email(),
                person.contact().phone(),
                person.origin()
        );
    }
}