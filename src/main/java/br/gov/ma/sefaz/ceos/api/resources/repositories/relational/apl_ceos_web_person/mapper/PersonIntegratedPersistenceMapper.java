package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.*;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonDetInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonDetOutput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetOrigin;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonDet;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PersonIntegratedPersistenceMapper {

  PckPersonDetInput personToPckPersonDetInput(Person person);

  @Mapping(source = "addressList", target = "personIntegrated.addressList")
  @Mapping(source = "vehicleList", target = "personIntegrated.vehicleList")
  @Mapping(source = "contact", target = "personIntegrated.contact")
  @Mapping(source = "person.updatedAt", target = "updatedAt")
  @Mapping(source = "person.name", target = "name")
  @Mapping(source = "person.cpf", target = "cpf")
  @Mapping(source = "person.municipality", target = "municipality")
  @Mapping(source = "person.uf", target = "uf")
  @Mapping(source = "person.rg", target = "rg")
  @Mapping(source = "person.birthDate", target = "birthDate")
  @Mapping(source = "person.origins", target = "origins")
  @Mapping(source = "origin", target = "personIntegrated.origin")
  @Mapping(source = "originDescription", target = "personIntegrated.originDescription")
  Person pckPersonDetOutputToPerson(PckPersonDetOutput output);

  default PckPersonDetOutput resultSetToPckPersonDetOutput(ResultSetPckPersonDet resultSet) {
    if (resultSet == null) {
      return null;
    }

    List<Address> addressList =
        resultSet.getAddressList().stream()
            .map(
                address ->
                    new Address(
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

    List<Vehicle> vehicleList =
        resultSet.getVehicleList().stream()
            .map(
                vehicle ->
                    new Vehicle(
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

    Contact contact =
        resultSet.getContactList().stream()
            .map(
                c ->
                    new Contact(
                        c.getDataCriacao(), c.getDataAtualizacao(), c.getContato(), null, null))
            .findFirst()
            .orElse(null);

    Person person =
        resultSet.getPersonIntegratedList().stream()
            .map(
                p ->
                    Person.builder()
                        .cpf(p.getCpf())
                        .name(p.getNome())
                        .rg(p.getRg())
                        .birthDate(p.getDataNascimento())
                        .municipality(p.getMunicipio())
                        .uf(p.getUf())
                        .build())
            .findFirst()
            .orElse(null);

    String origin =
        resultSet.getOriginList().stream().map(ResultSetOrigin::getOrigem).findFirst().orElse(null);
    String originDescription =
        resultSet.getOriginList().stream()
            .map(ResultSetOrigin::getDescricao)
            .findFirst()
            .orElse(null);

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
