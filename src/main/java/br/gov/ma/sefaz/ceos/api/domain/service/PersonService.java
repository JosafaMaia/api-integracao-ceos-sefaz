package br.gov.ma.sefaz.ceos.api.domain.service;

import br.gov.ma.sefaz.ceos.api.domain.entities.EnderecoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Origem;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import br.gov.ma.sefaz.ceos.api.domain.entities.PessoaFiltro;
import br.gov.ma.sefaz.ceos.api.domain.exceptions.FiltroInvalidoException;
import br.gov.ma.sefaz.ceos.api.domain.exceptions.PessoaNaoEncontradaException;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PersonGateway;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class PersonService {

  private final PersonGateway personGateway;

  public List<Pessoa> buscarPessoasPorCpfOuRgOuNome(PessoaFiltro pessoaFiltro) {
    validarFiltroPessoa(pessoaFiltro);
    List<Pessoa> foundPessoas = personGateway.getPessoaPorCpfOuNomeOuRg(pessoaFiltro);
    return CollectionUtils.isEmpty(foundPessoas)
        ? java.util.Collections.emptyList()
        : (StringUtils.hasText(pessoaFiltro.cpf()) || StringUtils.hasText(pessoaFiltro.rg()))
            ? List.of(aggregatePersonData(foundPessoas))
            : foundPessoas;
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

  public List<Pessoa> buscarPessoasPorEndereco(EnderecoFiltro enderecoFiltro) {
    validarFiltroEndereco(enderecoFiltro);
    return personGateway.buscarPessoasPorEndereco(enderecoFiltro);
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

  private void validarFiltroEndereco(EnderecoFiltro enderecoFiltro) {
    boolean possuiFiltroDeEndereco =
        Stream.of(
                enderecoFiltro.logradouro(),
                enderecoFiltro.numero(),
                enderecoFiltro.bairro(),
                enderecoFiltro.municipio(),
                enderecoFiltro.uf(),
                enderecoFiltro.cep())
            .anyMatch(StringUtils::hasText);

    boolean possuiFiltroDeData =
        enderecoFiltro.dataInicial() != null && enderecoFiltro.dataFinal() != null;

    if (!possuiFiltroDeEndereco && !possuiFiltroDeData) {
      throw new FiltroInvalidoException(
          "É necessário fornecer ao menos um filtro de endereço (street, number, district, municipality, uf, zip_code) OU um par de datas (start_date/end_date).");
    }

    if (possuiFiltroDeData) {
      validarPeriodoDeDatas(enderecoFiltro.dataInicial(), enderecoFiltro.dataFinal());
    }
  }

  private void validarPeriodoDeDatas(LocalDate dataInicial, LocalDate dataFinal) {
    if (dataInicial.isAfter(dataFinal)) {
      throw new FiltroInvalidoException("A data inicial não pode ser posterior à data final.");
    }

    if (ChronoUnit.MONTHS.between(dataInicial, dataFinal) > 6) {
      throw new FiltroInvalidoException(
          "O intervalo entre as datas não pode ser superior a seis meses.");
    }
  }

  private void validarFiltroPessoa(PessoaFiltro pessoaFiltro) {
    boolean nenhumFiltroPreenchido =
        Stream.of(pessoaFiltro.cpf(), pessoaFiltro.nome(), pessoaFiltro.rg())
            .noneMatch(StringUtils::hasText);

    if (nenhumFiltroPreenchido) {
      throw new FiltroInvalidoException(
          "É necessário fornecer ao menos um critério de busca: CPF, Nome ou RG.");
    }

    boolean possuiFiltroDeData =
        pessoaFiltro.dataInicial() != null && pessoaFiltro.dataFinal() != null;

    if (possuiFiltroDeData) {
      validarPeriodoDeDatas(pessoaFiltro.dataInicial(), pessoaFiltro.dataFinal());
    }
  }
}
