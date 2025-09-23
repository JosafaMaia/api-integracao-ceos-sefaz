package br.gov.ma.sefaz.ceos.api.domain.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.NFE;
import br.gov.ma.sefaz.ceos.api.domain.entities.NFEFiltro;
import java.util.List;

public interface NFEGateway {

  List<NFE> buscarNFES(NFEFiltro filtro);
}
