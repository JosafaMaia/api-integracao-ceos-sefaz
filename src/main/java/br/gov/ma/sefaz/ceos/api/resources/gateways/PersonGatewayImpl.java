package br.gov.ma.sefaz.ceos.api.resources.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.PersonRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.PersonIntegratedPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.mapper.PersonPersistenceMapper;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonConOutput;
import java.util.ArrayList;
import java.util.List;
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
  public Pessoa getPersonDataByCPF(Pessoa pessoa) {

    var pckPersonDetInput = personIntegratedPersistenceMapper.personToPckPersonDetInput(pessoa);

    var resultSetPckPersonDet = personRepository.searchPersonByCpf(pckPersonDetInput);

    if (resultSetPckPersonDet == null) {
      return null;
    }

    var personIntegrated =
        personIntegratedPersistenceMapper.resultSetPckPersonDetToPersonIntegrated(
            resultSetPckPersonDet);

    if (personIntegrated == null) {
      return null;
    }

    return null;
  }
}
