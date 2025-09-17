package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.*;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonDet;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.util.DateMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",uses = {DateMapper.class})
public interface PersonIntegratedPersistenceMapper {

  Pessoa resultSetPckPersonDetToPessoa(ResultSetPckPersonDet resultSet);
}
