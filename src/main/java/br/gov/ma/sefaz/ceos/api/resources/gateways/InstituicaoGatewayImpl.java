package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.Instituicao;
import br.gov.ma.sefaz.ceos.api.domain.entities.InstituicaoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.gateways.InstituicaoGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions.InstituicaoRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions.mapper.InstituicaoPersistenceMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InstituicaoGatewayImpl implements InstituicaoGateway {

  private final InstituicaoRepository instituicaoRepository;
  private final InstituicaoPersistenceMapper instituicaoPersistenceMapper;

  @Override
  public List<Instituicao> buscarInstituicoes(InstituicaoFiltro filtro) {
    var input = instituicaoPersistenceMapper.toPckInstitutionsConInput(filtro);
    var results = instituicaoRepository.buscarInstituicoes(input);
    return results.stream().map(instituicaoPersistenceMapper::toInstituicao).toList();
  }
}
