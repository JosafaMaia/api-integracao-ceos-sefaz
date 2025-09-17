package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.PckCompanyContactConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.ResultSetPckCompanyContactCon;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.hibernate.dialect.OracleTypes;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.StoredProcedure;

public class PckCompanyContactCon extends StoredProcedure {
  public PckCompanyContactCon(final JdbcTemplate jdbcTemplate) {
    super(jdbcTemplate, "pck_contacts_companies_con.executa");
    declareParameter(new SqlParameter("p_contato", Types.VARCHAR));
    declareParameter(new SqlParameter("p_pagina", Types.NUMERIC));
    declareParameter(
        new SqlOutParameter(
            "p_lista_retorno",
            OracleTypes.CURSOR,
            new BeanPropertyRowMapper<>(ResultSetPckCompanyContactCon.class)));
    declareParameter(new SqlOutParameter("p_cod_retorno", Types.VARCHAR));
    declareParameter(new SqlOutParameter("p_erro", Types.VARCHAR));
    compile();
  }

  public Map<String, Object> executa(PckCompanyContactConInput pckCompanyContactConInput) {

    HashMap<String, Object> input = new HashMap<>();

    input.put("p_contato", pckCompanyContactConInput.contato());
    input.put("p_pagina", pckCompanyContactConInput.pagina());
    return execute(input);
  }
}
