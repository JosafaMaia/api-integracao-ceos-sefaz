package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.specification;

import br.gov.ma.sefaz.ceos.api.application.controller.person.dto.request.PersonFilter;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.tables.PersonEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Cria Specifications JPA dinamicamente com base no PersonFilter fornecido.
 */
public class PersonSpecification {

    public static Specification<PersonEntity> comFiltro(PersonFilter filter) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Filtro de período por data de nascimento
            if (filter.startDate() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("birthDate"), filter.startDate()));
            }
            if (filter.endDate() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("birthDate"), filter.endDate()));
            }

            // Filtros de identificador
            if (StringUtils.hasText(filter.cpf())) {
                predicates.add(criteriaBuilder.equal(root.get("cpf"), filter.cpf()));
            }
            if (StringUtils.hasText(filter.name())) {
                // Usando 'like' para buscas parciais, ignorando maiúsculas/minúsculas
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), "%" + filter.name().toLowerCase() + "%"));
            }

            if (StringUtils.hasText(filter.rg())) {
                predicates.add(criteriaBuilder.equal(root.get("rg"), filter.rg()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}