package br.gov.ma.sefaz.ceos.api.domain.service;

import br.gov.ma.sefaz.ceos.api.domain.entities.CTE;
import br.gov.ma.sefaz.ceos.api.domain.entities.CTEFiltro;
import br.gov.ma.sefaz.ceos.api.domain.gateways.CTEGateway;
import br.gov.ma.sefaz.ceos.api.domain.validation.FiltroValidator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CTEService {

  private final CTEGateway cteGateway;

  public List<CTE> buscarCTES(CTEFiltro filtro) {
    validarFiltro(filtro);
    return cteGateway.buscarCTES(filtro);
  }

  private void validarFiltro(CTEFiltro filtro) {
    FiltroValidator.exigirAoMenosUmCampoTexto(
        "É necessário fornecer ao menos um critério de busca: access_key, issuer_document, recipient_document, ip ou um período de datas.",
        filtro.chaveAcesso(),
        filtro.documentoEmissor(),
        filtro.documentoDestinatario(),
        filtro.ip(),
        filtro.dataInicial() != null ? filtro.dataInicial().toString() : null,
        filtro.dataFinal() != null ? filtro.dataFinal().toString() : null);

    FiltroValidator.validarPeriodoDatasSeInformado(filtro.dataInicial(), filtro.dataFinal());
  }
}
