package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos.ResultSetPckNFEProdutosOutput;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.StoredProcedure;

/**
 * Stored procedure wrapper para listagem de produtos de uma NF-e.
 *
 * <p>Segue o mesmo padrão de PckNFECon, retornando um cursor em "p_lista_retorno" mapeado para
 * ResultSetPckNFEProdutosOutput.
 */
public class PckNFEProdutos extends StoredProcedure {

  public PckNFEProdutos(final JdbcTemplate jdbcTemplate) {
    // Nome do procedimento conforme padrão do projeto. Ajuste se necessário no banco.
    super(jdbcTemplate, "nfes_products_con.executa");

    declareParameter(new SqlParameter("p_chave_acesso", Types.VARCHAR));

    declareParameter(
        new SqlOutParameter(
            "p_lista_retorno",
            Types.REF_CURSOR,
            new BeanPropertyRowMapper<>(ResultSetPckNFEProdutosOutput.class)));
    declareParameter(new SqlOutParameter("p_cod_retorno", Types.VARCHAR));
    declareParameter(new SqlOutParameter("p_erro", Types.VARCHAR));

    compile();
  }

  public Map<String, Object> executa(String chaveAcesso) {
    HashMap<String, Object> in = new HashMap<>();
    in.put("p_chave_acesso", chaveAcesso);
    return execute(in);
  }
}
