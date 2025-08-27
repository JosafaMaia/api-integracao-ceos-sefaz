package br.gov.ma.sefaz.ceos.api.domain.service;

import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import br.gov.ma.sefaz.ceos.api.domain.entities.PessoaFiltro;
import br.gov.ma.sefaz.ceos.api.domain.exceptions.FiltroInvalidoException;
import br.gov.ma.sefaz.ceos.api.domain.exceptions.PessoaNaoEncontradaException;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class PersonService {

  private final PersonGateway personGateway;

  public List<Pessoa> buscarPessoasPorCpfOuRgOuNome(PessoaFiltro pessoaFiltro) {

    if (!StringUtils.hasText(pessoaFiltro.cpf())
        && !StringUtils.hasText(pessoaFiltro.nome())
        && !StringUtils.hasText(pessoaFiltro.rg())) {
      throw new FiltroInvalidoException(
          "É necessário fornecer ao menos um critério de busca: CPF, Nome ou RG.");
    }

    List<Pessoa> foundPessoas = personGateway.getPessoaPorCpfOuNomeOuRg(pessoaFiltro);

    if (CollectionUtils.isEmpty(foundPessoas)) {
      return java.util.Collections.emptyList();
    }

    if (StringUtils.hasText(pessoaFiltro.cpf()) || StringUtils.hasText(pessoaFiltro.rg())) {
      Pessoa aggregatedPessoa = aggregatePersonData(foundPessoas);
      return List.of(aggregatedPessoa);
    }
    return foundPessoas;
  }

  public Pessoa buscarPessoasPorCPF(String cpf) {
    return personGateway
        .buscarPessoasPorCPF(cpf)
        .orElseThrow(
            () -> new PessoaNaoEncontradaException("Pessoa não encontrada para o CPF: " + cpf));
  }

  public List<Pessoa> buscarPessoasPorContato(String contato) {
    return personGateway.buscarPessoasPorContato(contato);
  }

  private Pessoa aggregatePersonData(List<Pessoa> pessoas) {

    var dadosPrincipais =
        pessoas.stream()
            .filter(
                pessoa ->
                    pessoa.origens().stream().anyMatch(item -> !item.origem().contains("IPVA")))
            .findFirst()
            .orElse(pessoas.get(0));

    List<Origem> origensUnificadas =
        pessoas.stream()
            .flatMap(pessoa -> pessoa.origens().stream())
            .distinct()
            .sorted(Comparator.comparing(Origem::origem))
            .collect(Collectors.toList());

    return Pessoa.builder()
        .dadoPessoal(dadosPrincipais.dadoPessoal())
        .origens(origensUnificadas)
        .build();
  }
}
