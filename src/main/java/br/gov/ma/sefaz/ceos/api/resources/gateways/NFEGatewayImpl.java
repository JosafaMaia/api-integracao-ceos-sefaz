package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.NFE;
import br.gov.ma.sefaz.ceos.api.domain.entities.NFEFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.ProdutoNFE;
import br.gov.ma.sefaz.ceos.api.domain.gateways.NFEGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.NFERepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.mapper.NFEPersistenceMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NFEGatewayImpl implements NFEGateway {

  private final NFERepository nfeRepository;
  private final NFEPersistenceMapper nfePersistenceMapper;

  @Override
  public List<NFE> buscarNFES(NFEFiltro filtro) {
    var input = nfePersistenceMapper.toPckNFEConInput(filtro);
    var results = nfeRepository.buscarNFES(input);
    return results.stream().map(nfePersistenceMapper::toNFE).toList();
  }

  @Override
  public List<ProdutoNFE> buscarProdutosPorChave(String chaveAcesso) {
    var results = nfeRepository.buscarProdutosPorChave(chaveAcesso);
    return results.stream().map(nfePersistenceMapper::toProdutoNFE).toList();
  }
}
