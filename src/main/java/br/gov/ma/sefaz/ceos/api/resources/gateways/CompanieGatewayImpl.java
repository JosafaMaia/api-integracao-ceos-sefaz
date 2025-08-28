package br.gov.ma.sefaz.ceos.api.resources.gateways;

import java.util.List;

import org.springframework.stereotype.Component;

import br.gov.ma.sefaz.ceos.api.domain.entities.Companie;
import br.gov.ma.sefaz.ceos.api.domain.gateways.CompanieGateway;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CompanieGatewayImpl implements CompanieGateway {
	@Override
	public List<Companie> searchCompanieByNameCnpjOrStateRegistration(Companie companie) {
		// TODO Auto-generated method stub
		return null;
	}

}
