package br.gov.ma.sefaz.ceos.api.domain.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.ContatoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.EnderecoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import br.gov.ma.sefaz.ceos.api.domain.entities.PessoaFiltro;
import java.util.List;
import java.util.Optional;

public interface PessoaGateway {
  List<Pessoa> getPessoaPorCpfOuNomeOuRg(PessoaFiltro pessoaFiltro);

  Optional<Pessoa> buscarPessoasPorCPF(String cpf);

  List<Pessoa> buscarPessoasPorContato(ContatoFiltro contato);

  List<Pessoa> buscarPessoasPorEndereco(EnderecoFiltro enderecoFiltro);
}
