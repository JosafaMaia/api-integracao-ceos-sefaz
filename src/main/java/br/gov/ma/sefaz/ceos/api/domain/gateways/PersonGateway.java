package br.gov.ma.sefaz.ceos.api.domain.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import java.util.List;

public interface PersonGateway {
  List<Pessoa> getPessoaPorCpfOuNomeOuRg(Pessoa pessoa);

  Pessoa getPersonDataByCPF(Pessoa pessoa);
}
