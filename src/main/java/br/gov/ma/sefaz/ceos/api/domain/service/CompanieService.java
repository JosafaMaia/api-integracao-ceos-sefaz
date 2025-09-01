package br.gov.ma.sefaz.ceos.api.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.gov.ma.sefaz.ceos.api.domain.entities.Companie;
import br.gov.ma.sefaz.ceos.api.domain.entities.CompanieFiltro;
import br.gov.ma.sefaz.ceos.api.domain.gateways.CompanieGateway;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CompanieService {

	private final CompanieGateway companieGateway;
	
	public List<Companie> searchCompanieByNameCnpjOrStateRegistration(CompanieFiltro companie){
		var companies = companieGateway.searchCompanieByNameCnpjOrStateRegistration(companie);
		
		return null;
	}
}
