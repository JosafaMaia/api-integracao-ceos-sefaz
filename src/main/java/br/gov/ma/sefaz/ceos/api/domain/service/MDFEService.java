package br.gov.ma.sefaz.ceos.api.domain.service;

import br.gov.ma.sefaz.ceos.api.domain.entities.MDFE;
import br.gov.ma.sefaz.ceos.api.domain.entities.MDFEFiltro;
import br.gov.ma.sefaz.ceos.api.domain.gateways.MDFEGateway;
import br.gov.ma.sefaz.ceos.api.domain.validation.FiltroValidator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MDFEService {

  private final MDFEGateway mdfeGateway;

  public List<MDFE> buscarMDFES(MDFEFiltro filtro) {
    validarFiltro(filtro);
    return mdfeGateway.buscarMDFES(filtro);
  }

  private void validarFiltro(MDFEFiltro filtro) {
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
