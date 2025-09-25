package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_cte.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.CTE;
import br.gov.ma.sefaz.ceos.api.domain.entities.CTEFiltro;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_cte.pcks.dtos.PckCTEConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_cte.pcks.dtos.ResultSetPckCTEConOutput;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CTEPersistenceMapper {

  PckCTEConInput toPckCTEConInput(CTEFiltro filtro);

  CTE toCTE(ResultSetPckCTEConOutput output);
}
