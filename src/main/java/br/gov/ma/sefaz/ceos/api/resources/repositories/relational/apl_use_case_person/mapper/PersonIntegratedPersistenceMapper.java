package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.*;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.PckPersonDetInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.PckPersonDetOutput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.ResultSetOrigin;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.ResultSetPckPersonDet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonIntegratedPersistenceMapper {
    @Mapping(source = "person.cpf", target = "cpf")
    PckPersonDetInput personToPckPersonDetInput(PersonIntegrated person);

    @Mapping(source = "addressList", target = "addressList")
    @Mapping(source = "vehicleList", target = "vehicleList")
    @Mapping(source = "contact", target = "contact")
    @Mapping(source = "person", target = "person")
    @Mapping(source = "origin", target = "origin")
    @Mapping(source = "originDescription", target = "originDescription")
    PersonIntegrated pckPersonDetOutputToPersonIntegrated(PckPersonDetOutput output);

    default PckPersonDetOutput resultSetToPckPersonDetOutput(ResultSetPckPersonDet resultSet) {
        if (resultSet == null) {
            return null;
        }

        List<Address> addressList = resultSet.getAddressList().stream()
                .map(address -> new Address(
                        address.getDataCriacao(),
                        address.getDataAtualizacao(),
                        address.getLogradouro(),
                        address.getNumero(),
                        address.getBairro(),
                        address.getComplemento(),
                        address.getMunicipio(),
                        address.getUf(),
                        address.getCep()))
                .toList();

        List<Vehicle> vehicleList = resultSet.getVehicleList().stream()
                .map(vehicle -> new Vehicle(
                        vehicle.getTipo(),
                        vehicle.getAno(),
                        vehicle.getModelo(),
                        vehicle.getPlaca(),
                        vehicle.getPlacaAnterior(),
                        vehicle.getRenavam(),
                        vehicle.getChassi(),
                        vehicle.getDataInicio(),
                        vehicle.getDataFim()))
                .toList();

        Contact contact = resultSet.getContactList().stream()
                .map(c -> new Contact(
                        c.getDataCriacao(),
                        c.getDataAtualizacao(),
                        c.getContato()))
                .findFirst().orElse(null);

        Person person = resultSet.getPersonIntegratedList().stream()
                .map(p -> new Person(
                        p.getCpf(),
                        p.getNome(),
                        p.getRg(),
                        p.getDataNascimento(),
                        p.getMunicipio(),
                        p.getUf(),
                        null))
                .findFirst().orElse(null);

        String origin = resultSet.getOriginList().stream()
                .map(ResultSetOrigin::getOrigem).findFirst().orElse(null);
        String originDescription = resultSet.getOriginList().stream()
                .map(ResultSetOrigin::getDescricao).findFirst().orElse(null);

        PckPersonDetOutput personDetOutput = new PckPersonDetOutput();
        personDetOutput.setAddressList(addressList);
        personDetOutput.setVehicleList(vehicleList);
        personDetOutput.setContact(contact);
        personDetOutput.setPerson(person);
        personDetOutput.setOrigin(origin);
        personDetOutput.setOriginDescription(originDescription);

        return personDetOutput;
    }
}
