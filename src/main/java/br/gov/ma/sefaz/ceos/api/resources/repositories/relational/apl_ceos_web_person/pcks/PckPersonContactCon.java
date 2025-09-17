package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckPersonContactConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckPersonContactCon;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.hibernate.dialect.OracleTypes;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.StoredProcedure;

public class PckPersonContactCon extends StoredProcedure {
  public PckPersonContactCon(final JdbcTemplate jdbcTemplate) {
    super(jdbcTemplate, "Pck_contacts_persons_con.executa");
    declareParameter(new SqlParameter("p_contato", Types.VARCHAR));
    declareParameter(new SqlParameter("p_pagina", Types.NUMERIC));
    declareParameter(
        new SqlOutParameter(
            "p_lista_retorno",
            OracleTypes.CURSOR,
            new BeanPropertyRowMapper<>(ResultSetPckPersonContactCon.class)));
    declareParameter(new SqlOutParameter("p_cod_retorno", Types.VARCHAR));
    declareParameter(new SqlOutParameter("p_erro", Types.VARCHAR));
    compile();
  }

  public Map<String, Object> executa(PckPersonContactConInput pckPersonContactConInput) {

    HashMap<String, Object> input = new HashMap<>();

    input.put("p_contato", pckPersonContactConInput.contato());
    input.put("p_pagina", pckPersonContactConInput.pagina());
    return execute(input);
  }
}
