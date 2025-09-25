package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_mdfe.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.MDFE;
import br.gov.ma.sefaz.ceos.api.domain.entities.MDFEFiltro;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_mdfe.pcks.dtos.PckMDFEConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_mdfe.pcks.dtos.ResultSetPckMDFEConOutput;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MDFEPersistenceMapper {

  PckMDFEConInput toPckMDFEConInput(MDFEFiltro filtro);

  MDFE toMDFE(ResultSetPckMDFEConOutput output);
}
