package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.tables.PersonEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<PersonEntity, Long> {
}
