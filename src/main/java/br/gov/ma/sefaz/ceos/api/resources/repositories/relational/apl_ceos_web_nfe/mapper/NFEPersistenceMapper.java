package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.mapper;

import br.gov.ma.sefaz.ceos.api.domain.entities.NFE;
import br.gov.ma.sefaz.ceos.api.domain.entities.NFEFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.ProdutoNFE;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos.PckNFEConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos.ResultSetPckNFEConOutput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos.ResultSetPckNFEProdutosOutput;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NFEPersistenceMapper {

  PckNFEConInput toPckNFEConInput(NFEFiltro filtro);

  NFE toNFE(ResultSetPckNFEConOutput output);

  ProdutoNFE toProdutoNFE(ResultSetPckNFEProdutosOutput output);
}
