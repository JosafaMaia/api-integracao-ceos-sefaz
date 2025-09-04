package br.gov.ma.sefaz.ceos.api.domain.service;

import br.gov.ma.sefaz.ceos.api.domain.entities.Empresa;
import br.gov.ma.sefaz.ceos.api.domain.entities.EmpresaFiltro;
import br.gov.ma.sefaz.ceos.api.domain.gateways.EmpresaGateway;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmpresaService {

  private final EmpresaGateway companieGateway;

  public List<Empresa> searchCompanieByNameCnpjOrStateRegistration(EmpresaFiltro companie) {
    var companies = companieGateway.searchCompanieByNameCnpjOrStateRegistration(companie);

    return null;
  }
}
