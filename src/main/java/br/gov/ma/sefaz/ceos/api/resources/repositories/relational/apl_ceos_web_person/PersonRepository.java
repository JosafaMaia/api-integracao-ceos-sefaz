package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.PckPersonCon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.PckPersonDet;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.*;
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

    public List<ResultSetPckPersonConOutput> searchPersonsByCpfOrNameOrRg(PckPersonConInput input) {
        var pckPersonCon = new PckPersonCon(jdbcTemplate);
        var hashMap = pckPersonCon.executa(input);
        if (hashMap.containsKey("p_lista_retorno")) {
            return (List<ResultSetPckPersonConOutput>) hashMap.get("p_lista_retorno");
        }
        return Collections.emptyList();
    }

    public ResultSetPckPersonDet searchPersonByCpf(PckPersonDetInput input) {
        ResultSetPckPersonDet retorno = new ResultSetPckPersonDet();
        var pckPersonDet = new PckPersonDet(jdbcTemplate);
        var hashMap = pckPersonDet.executa(input);

        if (!hashMap.get("p_erro").equals("S")) {
            retorno.setAddressList((List<ResultSetAddress>) hashMap.get("p_lista_enderecos"));
            retorno.setVehicleList((List<ResultSetVehicle>) hashMap.get("p_lista_veiculos"));
            retorno.setOriginList((List<ResultSetOrigin>) hashMap.get("p_lista_origens"));
            retorno.setContactList((List<ResultSetContact>) hashMap.get("p_lista_contatos"));
            retorno.setPersonIntegratedList((List<ResultSetPersonIntegrated>) hashMap.get("p_lista_retorno"));
        }

        return retorno;
    }

    public List<ResultSetPckPersonConOutput> searchPersonsByContact(PckPersonConInput input) {
        var pckPersonCon = new PckPersonCon(jdbcTemplate);
        var hashMap = pckPersonCon.executa(input);
        if (hashMap.containsKey("p_lista_retorno")) {
            return (List<ResultSetPckPersonConOutput>) hashMap.get("p_lista_retorno");
        }
        return Collections.emptyList();
    }
}
