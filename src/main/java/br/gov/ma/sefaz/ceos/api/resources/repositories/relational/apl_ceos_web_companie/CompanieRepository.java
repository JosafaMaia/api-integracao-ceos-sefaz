package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie;

import java.util.Collections;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.PckCompanieCon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.PckCompanieConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.ResultSetPckCompanieConOutput;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CompanieRepository {

	private final JdbcTemplate jdbcTemplate;
	
	public List<ResultSetPckCompanieConOutput> searchCompanieByNameCnpjOrStateRegistration(PckCompanieConInput input) {
        var pckCompanieCon = new PckCompanieCon(jdbcTemplate);
        var hashMap = pckCompanieCon.executa(input);
        if (hashMap.containsKey("p_lista_retorno")) {
            return (List<ResultSetPckCompanieConOutput>) hashMap.get("p_lista_retorno");
        }
        return Collections.emptyList();
    }
}
