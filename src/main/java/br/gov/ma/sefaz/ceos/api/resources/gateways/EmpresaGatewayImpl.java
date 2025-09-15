package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.Empresa;
import br.gov.ma.sefaz.ceos.api.domain.entities.EmpresaFiltro;
import br.gov.ma.sefaz.ceos.api.domain.gateways.EmpresaGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.EmpresaRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.mapper.EmpresaPersistenceMapper;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmpresaGatewayImpl implements EmpresaGateway {

  private final EmpresaRepository empresaRepository;
  private final EmpresaPersistenceMapper empresaPersistenceMapper;

  @Override
  public List<Empresa> buscarEmpresaPorNomeOuCnpjOuRegistroEstadual(EmpresaFiltro empresaFiltro) {

    var pckCompanieConInput = empresaPersistenceMapper.toPckCompanieConInput(empresaFiltro);

    var results =
        empresaRepository.buscarEmpresaPorNomeOuCnpjOuRegistroEstadual(pckCompanieConInput);

    return Optional.ofNullable(results).orElseGet(Collections::emptyList).stream()
        .map(
            result -> {
              var dadoEmpresarial =
                  empresaPersistenceMapper.resultSetPckCompanieConOutputToCompanie(result);
              var origem = empresaPersistenceMapper.toOrigem(result);
              return Empresa.builder()
                  .dadoEmpresarial(dadoEmpresarial)
                  .origens(Collections.singletonList(origem))
                  .build();
            })
        .collect(Collectors.toList());
  }
}
