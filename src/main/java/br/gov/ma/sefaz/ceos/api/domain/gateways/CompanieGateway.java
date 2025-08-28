package br.gov.ma.sefaz.ceos.api.domain.gateways;

import java.util.List;

import br.gov.ma.sefaz.ceos.api.domain.entities.Companie;

public interface CompanieGateway {

	List<Companie>searchCompanieByNameCnpjOrStateRegistration(Companie companie);
}
