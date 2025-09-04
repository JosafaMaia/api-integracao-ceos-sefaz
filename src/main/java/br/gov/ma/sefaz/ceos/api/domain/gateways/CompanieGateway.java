package br.gov.ma.sefaz.ceos.api.domain.gateways;

import java.util.List;

import br.gov.ma.sefaz.ceos.api.domain.entities.Companie;
import br.gov.ma.sefaz.ceos.api.domain.entities.CompanieFiltro;

public interface CompanieGateway {

	List<Companie>searchCompanieByNameCnpjOrStateRegistration(CompanieFiltro companie);
}
