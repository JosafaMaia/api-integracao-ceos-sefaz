package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.PckPersonCon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.PckPersonConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.ResultSetPckPersonCon;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class PersonRepository {
    private final JdbcTemplate jdbcTemplate;

    public List<ResultSetPckPersonCon> searchPersonsByCpfOrNameOrRg(PckPersonConInput input) {
        var pckPersonCon = new PckPersonCon(jdbcTemplate);
        var hashMap = pckPersonCon.executa(input);
        if (hashMap.containsKey("p_lista_retorno")) {
            return (List<ResultSetPckPersonCon>) hashMap.get("p_lista_retorno");
        }
        return Collections.emptyList();
    }
}
