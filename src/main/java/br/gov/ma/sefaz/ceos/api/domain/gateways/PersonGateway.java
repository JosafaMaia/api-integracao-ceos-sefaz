package br.gov.ma.sefaz.ceos.api.domain.gateways;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;

import java.util.List;

public interface PersonGateway {

    /**
     * Busca pessoas com base nos critérios encapsulados no objeto de filtro.
     * A implementação deste método será responsável por traduzir o filtro
     * em uma consulta ao banco de dados.
     *
     * @param filter O objeto contendo todos os parâmetros de busca.
     * @return Uma lista de pessoas que correspondem aos filtros.
     */
    List<Person> findWithFilters(PersonFilter filter);
}
