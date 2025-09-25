package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.CTE;
import br.gov.ma.sefaz.ceos.api.domain.entities.CTEFiltro;
import br.gov.ma.sefaz.ceos.api.domain.gateways.CTEGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_cte.CTERepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_cte.mapper.CTEPersistenceMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CTEGatewayImpl implements CTEGateway {

  private final CTERepository cteRepository;
  private final CTEPersistenceMapper ctePersistenceMapper;

  @Override
  public List<CTE> buscarCTES(CTEFiltro filtro) {
    var input = ctePersistenceMapper.toPckCTEConInput(filtro);
    var results = cteRepository.buscarCTES(input);
    return results.stream().map(ctePersistenceMapper::toCTE).toList();
  }
}
