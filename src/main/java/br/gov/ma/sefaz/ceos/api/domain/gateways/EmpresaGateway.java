package br.gov.ma.sefaz.ceos.api.domain.gateways;

import br.gov.ma.sefaz.ceos.api.domain.entities.Empresa;
import br.gov.ma.sefaz.ceos.api.domain.entities.EmpresaFiltro;
import java.util.List;

public interface EmpresaGateway {

  List<Empresa> buscarEmpresaPorNomeOuCnpjOuRegistroEstadual(EmpresaFiltro empresaFiltro);
}
