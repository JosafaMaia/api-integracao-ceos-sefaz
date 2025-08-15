package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos;

import br.gov.ma.sefaz.ceos.api.domain.entities.Address;
import br.gov.ma.sefaz.ceos.api.domain.entities.Contact;
import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.domain.entities.Vehicle;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PckPersonDetOutput {
    private List<Address> addressList;
    private List<Vehicle> vehicleList;
    private Contact contact;
    private Person person;
    private String origin;
    private String originDescription;
}
