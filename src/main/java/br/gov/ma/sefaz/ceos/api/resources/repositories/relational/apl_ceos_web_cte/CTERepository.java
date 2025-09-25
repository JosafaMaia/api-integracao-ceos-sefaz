package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_cte;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_cte.pcks.PckCTECon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_cte.pcks.dtos.PckCTEConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_cte.pcks.dtos.ResultSetPckCTEConOutput;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CTERepository {

  private final JdbcTemplate jdbcTemplate;

  public List<ResultSetPckCTEConOutput> buscarCTES(PckCTEConInput input) {
    var pckCTECon = new PckCTECon(jdbcTemplate);
    var hashMap = pckCTECon.executa(input);
    if (hashMap.containsKey("p_lista_retorno")) {
      return (List<ResultSetPckCTEConOutput>) hashMap.get("p_lista_retorno");
    }
    return Collections.emptyList();
  }
}
