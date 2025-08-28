package br.gov.ma.sefaz.ceos.api.domain.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.EnderecoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import br.gov.ma.sefaz.ceos.api.domain.entities.PessoaFiltro;
import java.util.List;
import java.util.Optional;

public interface PersonGateway {
  List<Pessoa> getPessoaPorCpfOuNomeOuRg(PessoaFiltro pessoaFiltro);

  Optional<Pessoa> buscarPessoasPorCPF(String cpf);

  List<Pessoa> buscarPessoasPorContato(String contato);

  List<Pessoa> buscarPessoasPorEndereco(EnderecoFiltro enderecoFiltro);
}
