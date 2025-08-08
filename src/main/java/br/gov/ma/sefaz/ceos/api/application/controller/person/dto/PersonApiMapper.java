package br.gov.ma.sefaz.ceos.api.application.controller.person.dto;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.response.PersonResponse;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonApiMapper {

    PersonApiMapper INSTANCE = Mappers.getMapper(PersonApiMapper.class);

    /**
     * Converte uma entidade de domínio Person para o DTO de resposta da API PersonResponse.
     *
     * @param person A entidade de domínio.
     * @return O DTO de resposta da API.
     */
    PersonResponse toResponse(Person person);

    /**
     * Converte uma lista de entidades de domínio Person para uma lista de DTOs de resposta da API PersonResponse.
     *
     * @param people A lista de entidades de domínio.
     * @return A lista de DTOs de resposta da API.
     */
    List<PersonResponse> toResponseList(List<Person> people);
}
