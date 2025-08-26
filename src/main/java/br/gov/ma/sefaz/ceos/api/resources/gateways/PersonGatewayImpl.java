package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.PersonRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.PersonIntegratedPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.PersonPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonDetInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonConOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PersonGatewayImpl implements PersonGateway {

  private final PersonRepository personRepository;
  private final PersonPersistenceMapper personPersistenceMapper;
  private final PersonIntegratedPersistenceMapper personIntegratedPersistenceMapper;

  @Override
  public List<Pessoa> getPessoaPorCpfOuNomeOuRg(Pessoa pessoa) {

    var pckPersonConInput =
        personPersistenceMapper.pessoaFiltroToPckPersonConInput(pessoa.pessoaFiltro());

    List<ResultSetPckPersonConOutput> results =
        personRepository.buscarPessoasPorCpfOuNomeOuRg(pckPersonConInput);

    if (results == null) {
      return java.util.Collections.emptyList();
    }

    List<Pessoa> pessoas = new ArrayList<>();

    for (ResultSetPckPersonConOutput result : results) {
      List<Origem> origens = new ArrayList<>();
      var dadoPessoal = personPersistenceMapper.resultSetPckPersonConOutputToDadoPessoal(result);
      var origem = result.getOrigem();
      origens.add(Origem.builder().origem(origem).build());
      var pessoaDomain = Pessoa.builder().dadoPessoal(dadoPessoal).origens(origens).build();
      pessoas.add(pessoaDomain);
    }

    return pessoas;
  }

  @Override
  public Optional<Pessoa> buscarPessoasPorCPF(String cpf) {

    var pckPersonDetInput = PckPersonDetInput.builder().cpf(cpf).build();

    var resultSetPckPersonDet = personRepository.buscarPessoasPorCPF(pckPersonDetInput);

    if (resultSetPckPersonDet == null) {
      return Optional.empty();
    }

    var pessoa =
        personIntegratedPersistenceMapper.resultSetPckPersonDetToPessoa(resultSetPckPersonDet);

    if (pessoa == null) {
      return Optional.empty();
    }

    return Optional.of(pessoa);
  }
}
