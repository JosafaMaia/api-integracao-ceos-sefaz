package br.gov.ma.sefaz.ceos.api.domain.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.Instituicao;
import br.gov.ma.sefaz.ceos.api.domain.entities.InstituicaoFiltro;
import java.util.List;

public interface InstituicaoGateway {

  List<Instituicao> buscarInstituicoes(InstituicaoFiltro filtro);
}
