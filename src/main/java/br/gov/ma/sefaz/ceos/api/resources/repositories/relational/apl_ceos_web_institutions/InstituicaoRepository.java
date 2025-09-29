package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions.pcks.PckInstitutionsCon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions.pcks.dtos.PckInstitutionsConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions.pcks.dtos.ResultSetPckInstitutionsConOutput;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InstituicaoRepository {

  private final JdbcTemplate jdbcTemplate;

  @SuppressWarnings("unchecked")
  public List<ResultSetPckInstitutionsConOutput> buscarInstituicoes(PckInstitutionsConInput input) {
    var pckInstitutionsCon = new PckInstitutionsCon(jdbcTemplate);
    var hashMap = pckInstitutionsCon.executa(input);
    if (hashMap.containsKey("p_lista_retorno")) {
      return (List<ResultSetPckInstitutionsConOutput>) hashMap.get("p_lista_retorno");
    }
    return Collections.emptyList();
  }
}
