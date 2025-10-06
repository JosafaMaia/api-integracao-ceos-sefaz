package br.gov.ma.sefaz.ceos.api.domain.service;

import br.gov.ma.sefaz.ceos.api.domain.entities.NFE;
import br.gov.ma.sefaz.ceos.api.domain.entities.NFEFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.ProdutoNFE;
import br.gov.ma.sefaz.ceos.api.domain.gateways.NFEGateway;
import br.gov.ma.sefaz.ceos.api.domain.validation.FiltroValidator;
import java.util.List;
import java.util.stream.Stream;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NFEService {

  private final NFEGateway nfeGateway;

  public List<NFE> buscarNFES(NFEFiltro filtro) {
    validarFiltro(filtro);
    return nfeGateway.buscarNFES(filtro);
  }

  public List<ProdutoNFE> buscarProdutosPorChave(String chaveAcesso) {
    return nfeGateway.buscarProdutosPorChave(chaveAcesso);
  }

  private void validarFiltro(NFEFiltro filtro) {
    boolean hasTextFilter =
        Stream.of(
                filtro.chaveAcesso(),
                filtro.documentoEmissor(),
                filtro.documentoDestinatario(),
                filtro.ip())
            .anyMatch(s -> s != null && !s.isBlank());

    if (!hasTextFilter && filtro.dataInicial() == null) {
      throw new IllegalArgumentException(
          "É necessário fornecer ao menos um critério de busca: access_key, issuer_document, recipient_document, ip ou um período de datas.");
    }

    FiltroValidator.validarPeriodoDatasSeInformado(filtro.dataInicial(), filtro.dataFinal());
  }
}
