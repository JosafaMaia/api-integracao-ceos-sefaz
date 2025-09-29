package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions.pcks;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions.pcks.dtos.PckInstitutionsConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions.pcks.dtos.ResultSetPckInstitutionsConOutput;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.hibernate.dialect.OracleTypes;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.StoredProcedure;

public class PckInstitutionsCon extends StoredProcedure {
  public PckInstitutionsCon(final JdbcTemplate jdbcTemplate) {
    super(jdbcTemplate, "pck_institutions_con.executa");
    declareParameter(new SqlParameter("p_uf", Types.VARCHAR));
    declareParameter(new SqlParameter("p_municipio", Types.VARCHAR));
    declareParameter(new SqlParameter("p_nome", Types.VARCHAR));
    declareParameter(new SqlParameter("p_cnpj", Types.VARCHAR));
    declareParameter(new SqlParameter("p_pagina", Types.NUMERIC));

    declareParameter(
        new SqlOutParameter(
            "p_lista_retorno",
            OracleTypes.CURSOR,
            new BeanPropertyRowMapper<>(ResultSetPckInstitutionsConOutput.class)));
    declareParameter(new SqlOutParameter("p_cod_retorno", Types.VARCHAR));
    declareParameter(new SqlOutParameter("p_erro", Types.VARCHAR));

    compile();
  }

  public Map<String, Object> executa(PckInstitutionsConInput input) {

    HashMap<String, Object> in = new HashMap<>();

    in.put("p_uf", input.uf());
    in.put("p_municipio", input.municipio());
    in.put("p_nome", input.nome());
    in.put("p_cnpj", input.cnpj());
    in.put("p_pagina", input.pagina());

    return execute(in);
  }
}
