package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.PckNFECon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos.PckNFEConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos.ResultSetPckNFEConOutput;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NFERepository {

  private final JdbcTemplate jdbcTemplate;

  public List<ResultSetPckNFEConOutput> buscarNFES(PckNFEConInput input) {
    var pckNFECon = new PckNFECon(jdbcTemplate);
    var hashMap = pckNFECon.executa(input);
    if (hashMap.containsKey("p_lista_retorno")) {
      return (List<ResultSetPckNFEConOutput>) hashMap.get("p_lista_retorno");
    }
    return Collections.emptyList();
  }
}
