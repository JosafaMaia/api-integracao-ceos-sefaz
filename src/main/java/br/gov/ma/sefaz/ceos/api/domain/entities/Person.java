package br.gov.ma.sefaz.ceos.api.domain.entities;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import lombok.Builder;

import java.util.List;

@Builder
public record Person(

        String cpf,
        String name,
        String rg,
        String birthDate,
        String municipality,
        String uf,
        List<String> origin,
        Contact contact
) {


    /**
     * Método de fábrica para criar uma entidade Person a partir de um filtro de busca.
     * Usado para desacoplar a camada de serviço da conversão de DTO.
     */
    public static Person fromFilter(PersonFilter filter) {
        return Person.builder().cpf(filter.cpf()).name(filter.name()).rg(filter.rg()).build();
    }


}
