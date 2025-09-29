package br.gov.ma.sefaz.ceos.api.domain.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.ContatoFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Empresa;
import br.gov.ma.sefaz.ceos.api.domain.entities.EmpresaFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.EnderecoFiltro;
import java.util.List;
import java.util.Optional;

public interface EmpresaGateway {

  List<Empresa> buscarEmpresaPorNomeOuCnpjOuRegistroEstadual(EmpresaFiltro empresaFiltro);

  Optional<Empresa> buscarEmpresaPorCNPJ(String cnpj);

  List<Empresa> buscarEmpresasPorContato(ContatoFiltro contato);

  List<Empresa> buscarEmpresasPorEndereco(EnderecoFiltro enderecoFiltro);
}
