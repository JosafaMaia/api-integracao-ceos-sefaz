package br.gov.ma.sefaz.ceos.api.application.controller.person.mapper;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.PersonResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import org.mapstruct.Mapper;

/**
 * Mapper responsável pelas conversões entre DTOs da camada de API e entidades de domínio.
 */
@Mapper(componentModel = "spring")
public interface PersonMapper {

    Person toDomain(PersonFilter request);

    /**
     * Converte a entidade de domínio Person para o DTO de resposta da API PersonResponse.
     * A implementação default garante que a construção do objeto de resposta seja explícita,
     * evitando problemas com a geração de código do MapStruct e garantindo a estrutura JSON "plana".
     *
     * @param person A entidade de domínio a ser convertida.
     * @return O DTO de resposta para a API.
     */
    default PersonResponse toResponse(Person person) {
        if (person == null) {
            return null;
        }
        return new PersonResponse(
                person.name(),
                person.cpf(),
                person.municipality(),
                person.uf(),
                person.rg(),
                person.birthDate(),
                person.origin()
        );
    }
}
