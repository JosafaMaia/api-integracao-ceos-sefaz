package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.PckNFECon;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.PckNFEProdutos;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos.PckNFEConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos.ResultSetPckNFEConOutput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos.ResultSetPckNFEProdutosOutput;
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

  public List<ResultSetPckNFEProdutosOutput> buscarProdutosPorChave(String chaveAcesso) {
    var pckNFEProdutos = new PckNFEProdutos(jdbcTemplate);
    var hashMap = pckNFEProdutos.executa(chaveAcesso);
    if (hashMap.containsKey("p_lista_retorno")) {
      return (List<ResultSetPckNFEProdutosOutput>) hashMap.get("p_lista_retorno");
    }
    return Collections.emptyList();
  }
}
