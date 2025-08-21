package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonConOutput;
import org.mapstruct.Mapper;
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
     * Converte o resultado bruto da procedure (uma lista de linhas) em um único DTO de saída limpo.
     * Esta é a implementação da regra de transformação da camada de persistência para o domínio.
     */
    default List<Person> toDomain(List<ResultSetPckPersonConOutput> resultSet) {
        if (CollectionUtils.isEmpty(resultSet)) {
            return java.util.Collections.emptyList();
        }


        return resultSet.stream()
                .map(row -> new Person(
                        row.getCpf(), row.getName(), row.getRg(),
                        row.getBirthDate(), row.getMunicipality(), row.getUf(),
                        List.of(row.getOrigin())
                ))
                .collect(Collectors.toList());
    }
}
