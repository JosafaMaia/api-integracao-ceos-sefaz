package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_mdfe;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_mdfe.pcks.PckMDFECon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_mdfe.pcks.dtos.PckMDFEConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_mdfe.pcks.dtos.ResultSetPckMDFEConOutput;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MDFERepository {

  private final JdbcTemplate jdbcTemplate;

  public List<ResultSetPckMDFEConOutput> buscarMDFES(PckMDFEConInput input) {
    var pckMDFECon = new PckMDFECon(jdbcTemplate);
    var hashMap = pckMDFECon.executa(input);
    if (hashMap.containsKey("p_lista_retorno")) {
      return (List<ResultSetPckMDFEConOutput>) hashMap.get("p_lista_retorno");
    }
    return Collections.emptyList();
  }
}
