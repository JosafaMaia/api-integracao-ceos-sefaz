package br.gov.ma.sefaz.ceos.api.domain.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import java.util.List;
import java.util.Optional;

public interface PersonGateway {
  List<Pessoa> getPessoaPorCpfOuNomeOuRg(Pessoa pessoa);

  Optional<Pessoa> buscarPessoasPorCPF(String cpf);

  List<Pessoa> buscarPessoasPorContato(String contato);
}
