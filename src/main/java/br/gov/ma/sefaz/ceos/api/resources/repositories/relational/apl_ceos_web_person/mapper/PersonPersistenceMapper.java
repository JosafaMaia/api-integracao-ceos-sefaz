package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.Person;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonDetOutput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonConOutput;
import java.util.List;
import java.util.stream.Collectors;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.util.CollectionUtils;

@Mapper(componentModel = "spring")
public interface PersonPersistenceMapper {

  @Mapping(target = "startDate", ignore = true)
  @Mapping(target = "endDate", ignore = true)
  @Mapping(target = "page", ignore = true)
  PckPersonConInput personToPckPersonConInput(Person person);

  @Mapping(source = "person", target = ".")
  @Mapping(target = "contact", ignore = true)
  Person pckPersonDetOutputToPerson(PckPersonDetOutput output);

  /**
   * Converte o resultado bruto da procedure (uma lista de linhas) em um único DTO de saída limpo.
   * Esta é a implementação da regra de transformação da camada de persistência para o domínio.
   */
  default List<Person> toDomain(List<ResultSetPckPersonConOutput> resultSet) {
    if (CollectionUtils.isEmpty(resultSet)) {
      return java.util.Collections.emptyList();
    }

    return resultSet.stream()
        .map(
            row ->
                Person.builder()
                    .cpf(row.getCpf())
                    .name(row.getName())
                    .rg(row.getRg())
                    .birthDate(row.getBirthDate())
                    .municipality(row.getMunicipality())
                    .uf(row.getUf())
                    .origins(List.of(row.getOrigin()))
                    .build())
        .collect(Collectors.toList());
  }
}
