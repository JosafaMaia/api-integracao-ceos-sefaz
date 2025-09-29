package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.ContatoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Empresa;
import br.gov.ma.sefaz.ceos.api.domain.entities.EmpresaFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.EnderecoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.gateways.EmpresaGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.EmpresaRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.mapper.EmpresaContatoPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.mapper.EmpresaIntegradaPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.mapper.EmpresaPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.mapper.EnderecoEmpresaPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.PckCompanyContactConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.PckEmpresaDetInput;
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
  private final EmpresaIntegradaPersistenceMapper empresaIntegradaPersistenceMapper;
  private final EmpresaContatoPersistenceMapper empresaContatoPersistenceMapper;
  private final EnderecoEmpresaPersistenceMapper enderecoEmpresaPersistenceMapper;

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

  @Override
  public Optional<Empresa> buscarEmpresaPorCNPJ(String cnpj) {
    return Optional.ofNullable(PckEmpresaDetInput.builder().cnpj(cnpj).build())
        .map(empresaRepository::buscarEmpresaPorCNPJ)
        .map(empresaIntegradaPersistenceMapper::toDomain);
  }

  @Override
  public List<Empresa> buscarEmpresasPorContato(ContatoFiltro contatoFiltro) {
    var pckCompanyContactConInput =
        PckCompanyContactConInput.builder()
            .contato(contatoFiltro.contato())
            .pagina(contatoFiltro.pagina())
            .build();

    var results = empresaRepository.buscarEmpresasPorContato(pckCompanyContactConInput);

    if (results == null || results.isEmpty()) {
      return Collections.emptyList();
    }

    return results.stream()
        .map(
            result ->
                Empresa.builder()
                    .dadoEmpresarial(
                        empresaContatoPersistenceMapper
                            .resultSetPckCompanyContactConToDadoEmpresarial(result))
                    .contatos(
                        Collections.singletonList(
                            empresaContatoPersistenceMapper.resultSetPckCompanyContactConToContato(
                                result)))
                    .origens(
                        Collections.singletonList(
                            empresaContatoPersistenceMapper.resultSetPckCompanyContactConToOrigem(
                                result)))
                    .build())
        .collect(Collectors.toList());
  }

  @Override
  public List<Empresa> buscarEmpresasPorEndereco(EnderecoFiltro enderecoFiltro) {
    var pckEnderecoEmpresaConInput =
        enderecoEmpresaPersistenceMapper.enderecoFiltroToPckEnderecoEmpresaConInput(enderecoFiltro);
    var results = empresaRepository.buscarEmpresasPorEndereco(pckEnderecoEmpresaConInput);

    return Optional.ofNullable(results).orElseGet(Collections::emptyList).stream()
        .map(
            result -> {
              var dadoEmpresarial =
                  enderecoEmpresaPersistenceMapper.resultSetToDadoEmpresarial(result);
              var endereco = enderecoEmpresaPersistenceMapper.resultSetToEndereco(result);
              var origem = enderecoEmpresaPersistenceMapper.resultSetToOrigem(result);
              return Empresa.builder()
                  .dadoEmpresarial(dadoEmpresarial)
                  .endereco(endereco)
                  .origens(Collections.singletonList(origem))
                  .build();
            })
        .collect(Collectors.toList());
  }
}
