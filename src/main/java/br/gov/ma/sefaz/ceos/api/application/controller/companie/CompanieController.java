package br.gov.ma.sefaz.ceos.api.application.controller.companie;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.ma.sefaz.ceos.api.application.controller.companie.dto.request.CompanieRequest;
import br.gov.ma.sefaz.ceos.api.application.controller.companie.dto.response.CompanieResponse;
import br.gov.ma.sefaz.ceos.api.application.controller.companie.mapper.CompanieMapper;
import br.gov.ma.sefaz.ceos.api.domain.service.CompanieService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/companies")
@RequiredArgsConstructor
@Tag(name = "Empresas", description = "Operações para o recurso de Empresa.")
public class CompanieController {
	
	private final CompanieMapper companieMapper;
	private final CompanieService companieService;

	@GetMapping
	public ResponseEntity<List<CompanieResponse>> searchCompanie(CompanieRequest companieRequest){
	 	var companieFiltro = companieMapper.companieRequestToCompanieFiltro(companieRequest);
	 
	 	companieService.searchCompanieByNameCnpjOrStateRegistration(companieFiltro);
		return null;
	}
}
