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
  public List<Empresa> searchCompanieByNameCnpjOrStateRegistration(EmpresaFiltro empresaFiltro) {
    var pckCompanieConInput =
        empresaPersistenceMapper.companieFiltroToPckCompanieConInput(empresaFiltro);

    var companies =
        empresaRepository.searchCompanieByNameCnpjOrStateRegistration(pckCompanieConInput);

    return Optional.ofNullable(companies).orElseGet(Collections::emptyList).stream()
        .map(
            result -> {
              var dadosEmpresa =
                  empresaPersistenceMapper.resultSetPckCompanieConOutputToCompanie(result);
              //  var origem = personPersistenceMapper.resultSetPckPersonContactConToOrigem(result);
              return Empresa.builder()
                  .name(dadosEmpresa.name())
                  .cnpj(dadosEmpresa.cnpj())
                  .stateRegistration(dadosEmpresa.stateRegistration())
                  .nomeFantasia(dadosEmpresa.nomeFantasia())
                  .dataInicio(dadosEmpresa.dataInicio())
                  .build();
            })
        .collect(Collectors.toList());
  }
}
