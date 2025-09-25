package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.MDFE;
import br.gov.ma.sefaz.ceos.api.domain.entities.MDFEFiltro;
import br.gov.ma.sefaz.ceos.api.domain.gateways.MDFEGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_mdfe.MDFERepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_mdfe.mapper.MDFEPersistenceMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MDFEGatewayImpl implements MDFEGateway {

  private final MDFERepository mdfeRepository;
  private final MDFEPersistenceMapper mdfePersistenceMapper;

  @Override
  public List<MDFE> buscarMDFES(MDFEFiltro filtro) {
    var input = mdfePersistenceMapper.toPckMDFEConInput(filtro);
    var results = mdfeRepository.buscarMDFES(input);
    return results.stream().map(mdfePersistenceMapper::toMDFE).toList();
  }
}
