package br.gov.ma.sefaz.ceos.api.domain.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.CTE;
import br.gov.ma.sefaz.ceos.api.domain.entities.CTEFiltro;
import java.util.List;

public interface CTEGateway {

  List<CTE> buscarCTES(CTEFiltro filtro);
}
