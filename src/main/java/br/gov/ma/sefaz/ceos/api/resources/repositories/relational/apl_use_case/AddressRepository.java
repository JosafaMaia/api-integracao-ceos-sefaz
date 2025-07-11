package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case;

import org.springframework.data.jpa.repository.JpaRepository;
import br.gov.ma.sefaz.ceos.api.domain.entities.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

}
