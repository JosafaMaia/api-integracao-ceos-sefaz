package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.PckEmpresaCon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.PckCompanieConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.ResultSetPckCompanieConOutput;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmpresaRepository {

  private final JdbcTemplate jdbcTemplate;

  public List<ResultSetPckCompanieConOutput> buscarEmpresaPorNomeOuCnpjOuRegistroEstadual(
      PckCompanieConInput input) {
    var pckEmpresaCon = new PckEmpresaCon(jdbcTemplate);
    var hashMap = pckEmpresaCon.executa(input);
    if (hashMap.containsKey("p_lista_retorno")) {
      return (List<ResultSetPckCompanieConOutput>) hashMap.get("p_lista_retorno");
    }
    return Collections.emptyList();
  }
}
