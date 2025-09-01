package br.gov.ma.sefaz.ceos.api.resources.gateways;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import br.gov.ma.sefaz.ceos.api.domain.entities.Companie;
import br.gov.ma.sefaz.ceos.api.domain.entities.CompanieFiltro;
import br.gov.ma.sefaz.ceos.api.domain.entities.Pessoa;
import br.gov.ma.sefaz.ceos.api.domain.gateways.CompanieGateway;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.CompanieRepository;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.mapper.CompaniePersistenceMapper;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CompanieGatewayImpl implements CompanieGateway {
	
	private final CompanieRepository companieRepository;
	private final CompaniePersistenceMapper companiePersistenceMapper;
	
	@Override
	public List<Companie> searchCompanieByNameCnpjOrStateRegistration(CompanieFiltro companieFiltro) {
		var pckCompanieConInput = companiePersistenceMapper.companieFiltroToPckCompanieConInput(companieFiltro);
		
		var companies = companieRepository.searchCompanieByNameCnpjOrStateRegistration(pckCompanieConInput);
		
		return Optional.ofNullable(companies).orElseGet(Collections::emptyList).stream()
		        .map(
		            result -> {
		              var dadosEmpresa = companiePersistenceMapper.resultSetPckCompanieConOutputToCompanie(result);
		            //  var origem = personPersistenceMapper.resultSetPckPersonContactConToOrigem(result);
		              return Companie.builder()
		                  .name(dadosEmpresa.name()) 
		            	  .cnpj(dadosEmpresa.cnpj())
		                  .stateRegistration(dadosEmpresa.stateRegistration())
		                  .nomeFantasia(dadosEmpresa.nomeFantasia())
		                  .dataInicio(dadosEmpresa.dataInicio())
		                  .build();
		            })
		        .collect(Collectors.toList());
	}

}
