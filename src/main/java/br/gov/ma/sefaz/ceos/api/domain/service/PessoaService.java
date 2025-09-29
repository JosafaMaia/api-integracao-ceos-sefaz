package br.gov.ma.sefaz.ceos.api.domain.service;

import br.gov.ma.sefaz.ceos.api.domain.entities.ContatoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.EnderecoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import br.gov.ma.sefaz.ceos.api.domain.entities.PessoaFiltro;
import br.gov.ma.sefaz.ceos.api.domain.exceptions.FiltroInvalidoException;
import br.gov.ma.sefaz.ceos.api.domain.exceptions.PessoaNaoEncontradaException;
import br.gov.ma.sefaz.ceos.api.domain.gateways.PessoaGateway;
import br.gov.ma.sefaz.ceos.api.domain.validation.FiltroValidator;
import java.util.List;
import java.util.stream.Stream;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class PessoaService {

  private final PessoaGateway pessoaGateway;
  private final ConsolidacaoService consolidacaoService;

  public List<Pessoa> buscarPessoasPorCpfOuRgOuNome(PessoaFiltro pessoaFiltro) {
    validarFiltroPessoa(pessoaFiltro);
    List<Pessoa> foundPessoas = pessoaGateway.getPessoaPorCpfOuNomeOuRg(pessoaFiltro);
    return CollectionUtils.isEmpty(foundPessoas)
        ? java.util.Collections.emptyList()
        : (StringUtils.hasText(pessoaFiltro.cpf()) || StringUtils.hasText(pessoaFiltro.rg()))
            ? List.of(consolidarDadosPessoais(foundPessoas))
            : foundPessoas;
  }

  public Pessoa buscarPessoasPorCPF(PessoaFiltro pessoaFiltro) {
    validarFiltroPessoa(pessoaFiltro);
    return pessoaGateway
        .buscarPessoasPorCPF(pessoaFiltro.cpf())
        .orElseThrow(
            () ->
                new PessoaNaoEncontradaException(
                    "Pessoa não encontrada para o CPF: " + pessoaFiltro.cpf()));
  }

  public List<Pessoa> buscarPessoasPorContato(ContatoFiltro contatoFiltro) {
    if (!StringUtils.hasText(contatoFiltro.contato()) || contatoFiltro.pagina() == null) {
      throw new FiltroInvalidoException(
          "É necessário fornecer os seguintes parâmetros: contato e pagina.");
    }
    return pessoaGateway.buscarPessoasPorContato(contatoFiltro);
  }

  public List<Pessoa> buscarPessoasPorEndereco(EnderecoFiltro enderecoFiltro) {
    FiltroValidator.validarFiltroEndereco(enderecoFiltro);
    return pessoaGateway.buscarPessoasPorEndereco(enderecoFiltro);
  }

  private Pessoa consolidarDadosPessoais(List<Pessoa> pessoas) {
    return consolidacaoService.consolidar(
        pessoas,
        Pessoa::origens,
        (pessoaPrincipal, origensUnificadas) ->
            Pessoa.builder()
                .dadoPessoal(pessoaPrincipal.dadoPessoal())
                .enderecos(pessoaPrincipal.enderecos())
                .veiculos(pessoaPrincipal.veiculos())
                .contatos(pessoaPrincipal.contatos())
                .endereco(pessoaPrincipal.endereco())
                .origens(origensUnificadas)
                .build());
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
      FiltroValidator.validarPeriodoDeDatas(pessoaFiltro.dataInicial(), pessoaFiltro.dataFinal());
    }
  }
}
