package br.gov.ma.sefaz.ceos.api.domain.service;


import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonService {


    private final PersonGateway personGateway;

    /**
     * Encontra pessoas com base nos critérios encapsulados no objeto de filtro.
     *
     * @param filter O objeto contendo todos os parâmetros de busca.
     * @return Uma lista de pessoas que correspondem aos filtros.
     */
    public List<Person> findWithFilters(PersonFilter filter) {
        return personGateway.findWithFilters(filter);
    }
}