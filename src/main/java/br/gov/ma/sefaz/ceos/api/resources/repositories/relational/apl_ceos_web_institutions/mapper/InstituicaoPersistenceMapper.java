package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.Instituicao;
import br.gov.ma.sefaz.ceos.api.domain.entities.InstituicaoFiltro;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions.pcks.dtos.PckInstitutionsConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions.pcks.dtos.ResultSetPckInstitutionsConOutput;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InstituicaoPersistenceMapper {

  PckInstitutionsConInput toPckInstitutionsConInput(InstituicaoFiltro filtro);

  Instituicao toInstituicao(ResultSetPckInstitutionsConOutput output);
}
