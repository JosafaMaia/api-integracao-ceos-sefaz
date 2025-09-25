package br.gov.ma.sefaz.ceos.api.domain.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.MDFE;
import br.gov.ma.sefaz.ceos.api.domain.entities.MDFEFiltro;
import java.util.List;

public interface MDFEGateway {

  List<MDFE> buscarMDFES(MDFEFiltro filtro);
}
