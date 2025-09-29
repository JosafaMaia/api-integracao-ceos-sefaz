package br.gov.ma.sefaz.ceos.api.domain.service;

import br.gov.ma.sefaz.ceos.api.domain.entities.Instituicao;
import br.gov.ma.sefaz.ceos.api.domain.entities.InstituicaoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.gateways.InstituicaoGateway;
import br.gov.ma.sefaz.ceos.api.domain.validation.FiltroValidator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InstituicaoService {

  private final InstituicaoGateway instituicaoGateway;

  public List<Instituicao> buscarInstituicoes(InstituicaoFiltro filtro) {
    validarFiltroUnico(filtro);
    return instituicaoGateway.buscarInstituicoes(filtro);
  }

  private void validarFiltroUnico(InstituicaoFiltro filtro) {
    FiltroValidator.exigirExatamenteUmCampoTexto(
        "É necessário fornecer exatamente um critério de busca: uf, municipality, name ou cnpj.",
        "Apenas um filtro deve ser informado por requisição: uf, municipality, name ou cnpj.",
        filtro.uf(),
        filtro.municipio(),
        filtro.nome(),
        filtro.cnpj());
  }
}
