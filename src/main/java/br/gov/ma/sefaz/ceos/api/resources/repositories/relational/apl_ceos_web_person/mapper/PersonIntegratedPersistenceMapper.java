package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.*;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonDetInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonDet;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PersonIntegratedPersistenceMapper {

  PckPersonDetInput personToPckPersonDetInput(Pessoa pessoa);

  PersonIntegrated resultSetPckPersonDetToPersonIntegrated(ResultSetPckPersonDet resultSet);
}
