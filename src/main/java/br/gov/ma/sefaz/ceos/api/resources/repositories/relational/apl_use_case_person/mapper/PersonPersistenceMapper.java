package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.PckPersonConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.PckPersonConOutput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.ResultSetPckPersonCon;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper responsável pela conversão entre o modelo de domínio Person e a
 * entidade de persistência PersonEntity, além de DTOs da camada de persistência.
 * Esta interface pertence à camada de infraestrutura.
 */
@Mapper(componentModel = "spring")
public interface PersonPersistenceMapper {

    PckPersonConInput personToPckPersonConInput(Person person);

    /**
     * Converte o DTO de persistência limpo para a entidade de domínio Person.
     * As anotações @Mapping garantem que a conversão seja explícita e robusta,
     * evitando falhas silenciosas no mapeamento para o record de domínio.
     */
    @Mapping(source = "name", target = "name")
    @Mapping(source = "cpf", target = "cpf")
    @Mapping(source = "rg", target = "rg")
    @Mapping(source = "birthDate", target = "birthDate")
    @Mapping(source = "municipality", target = "municipality")
    @Mapping(source = "uf", target = "uf")
    @Mapping(source = "origin", target = "origin")
    Person pckPersonConOutPutToPerson(PckPersonConOutput output);

    /**
     * Converte o resultado bruto da procedure (uma lista de linhas) em um único DTO de saída limpo.
     */
    default PckPersonConOutput resultSetToPckPersonConOutput(List<ResultSetPckPersonCon> resultSet) {
        if (CollectionUtils.isEmpty(resultSet)) {
            return null;
        }

        ResultSetPckPersonCon firstRow = resultSet.stream().filter(resultSetPckPersonCon -> !resultSetPckPersonCon.getOrigin().equals("IPVA")).findFirst().orElse(null);
        List<String> origins = resultSet.stream()
                .map(ResultSetPckPersonCon::getOrigin)
                .collect(Collectors.toList());

        PckPersonConOutput output = new PckPersonConOutput();
        output.setName(firstRow.getName());
        output.setCpf(firstRow.getCpf());
        output.setMunicipality(firstRow.getMunicipality());
        output.setUf(firstRow.getUf());
        output.setRg(firstRow.getRg());
        output.setBirthDate(firstRow.getBirthDate());
        output.setOrigin(origins);

        return output;
    }
}
