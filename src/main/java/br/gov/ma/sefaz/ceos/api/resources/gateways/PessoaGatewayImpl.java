package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.ContatoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.EnderecoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import br.gov.ma.sefaz.ceos.api.domain.entities.PessoaFiltro;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PessoaGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.PessoaRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.EnderecoPessoaPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.PersonIntegratedPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.PessoaContatoPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.PessoaPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonContactConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonDetInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonConOutput;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PessoaGatewayImpl implements PessoaGateway {

  private final PessoaRepository pessoaRepository;
  private final PessoaPersistenceMapper pessoaPersistenceMapper;
  private final PersonIntegratedPersistenceMapper personIntegratedPersistenceMapper;
  private final PessoaContatoPersistenceMapper pessoaContatoPersistenceMapper;
  private final EnderecoPessoaPersistenceMapper enderecoPessoaPersistenceMapper;

  @Override
  public List<Pessoa> getPessoaPorCpfOuNomeOuRg(PessoaFiltro pessoaFiltro) {

    var pckPersonConInput = pessoaPersistenceMapper.pessoaFiltroToPckPersonConInput(pessoaFiltro);

    List<ResultSetPckPersonConOutput> results =
        pessoaRepository.buscarPessoasPorCpfOuNomeOuRg(pckPersonConInput);

    return Optional.ofNullable(results).orElseGet(Collections::emptyList).stream()
        .map(
            result -> {
              var dadoPessoal =
                  pessoaPersistenceMapper.resultSetPckPersonConOutputToDadoPessoal(result);
              var origem = pessoaPersistenceMapper.resultSetPckPersonContactConToOrigem(result);
              return Pessoa.builder()
                  .dadoPessoal(dadoPessoal)
                  .origens(Collections.singletonList(origem))
                  .build();
            })
        .collect(Collectors.toList());
  }

  @Override
  public Optional<Pessoa> buscarPessoasPorCPF(String cpf) {

    return Optional.ofNullable(PckPersonDetInput.builder().cpf(cpf).build())
        .map(pessoaRepository::buscarPessoasPorCPF)
        .map(personIntegratedPersistenceMapper::resultSetPckPersonDetToPessoa);
  }

  @Override
  public List<Pessoa> buscarPessoasPorContato(ContatoFiltro contatoFiltro) {

    var pckPersonContactConInput =
        PckPersonContactConInput.builder()
            .contato(contatoFiltro.contato())
            .pagina(contatoFiltro.pagina())
            .build();

    var results = pessoaRepository.buscarPessoasPorContato(pckPersonContactConInput);

    if (results == null || results.isEmpty()) {
      return Collections.emptyList();
    }

    return results.stream()
        .map(
            result ->
                Pessoa.builder()
                    .dadoPessoal(
                        pessoaContatoPersistenceMapper.resultSetPckPersonContactConToDadoPessoal(
                            result))
                    .contatos(
                        Collections.singletonList(
                            pessoaContatoPersistenceMapper.resultSetPckPersonContactConToContato(
                                result)))
                    .origens(
                        Collections.singletonList(
                            pessoaContatoPersistenceMapper.resultSetPckPersonContactConToOrigem(
                                result)))
                    .build())
        .collect(Collectors.toList());
  }

  @Override
  public List<Pessoa> buscarPessoasPorEndereco(EnderecoFiltro enderecoFiltro) {
    var pckEnderecoPessoaConInput =
        enderecoPessoaPersistenceMapper.enderecoFiltroToPckEnderecoPessoaConInput(enderecoFiltro);
    var results = pessoaRepository.buscarPessoasPorEndereco(pckEnderecoPessoaConInput);

    return Optional.ofNullable(results).orElseGet(Collections::emptyList).stream()
        .map(
            result -> {
              var dadoPessoal = enderecoPessoaPersistenceMapper.resultSetToDadoPessoal(result);
              var endereco = enderecoPessoaPersistenceMapper.resultSetToEndereco(result);
              var origem = enderecoPessoaPersistenceMapper.resultSetToOrigem(result);
              return Pessoa.builder()
                  .dadoPessoal(dadoPessoal)
                  .endereco(endereco)
                  .origens(Collections.singletonList(origem))
                  .build();
            })
        .collect(Collectors.toList());
  }
}
