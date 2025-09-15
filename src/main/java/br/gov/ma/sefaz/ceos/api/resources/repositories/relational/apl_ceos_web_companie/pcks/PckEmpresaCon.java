package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.PckCompanieConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.ResultSetPckCompanieConOutput;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.hibernate.dialect.OracleTypes;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.StoredProcedure;

public class PckEmpresaCon extends StoredProcedure {

  public PckEmpresaCon(final JdbcTemplate jdbcTemplate) {
    super(jdbcTemplate, "pck_empresa_con.executa");
    declareParameter(new SqlParameter("p_nome", Types.VARCHAR));
    declareParameter(new SqlParameter("p_cnpj", Types.VARCHAR));
    declareParameter(new SqlParameter("p_registro_estadual", Types.VARCHAR));
    declareParameter(new SqlParameter("p_data_inicio", Types.VARCHAR));
    declareParameter(new SqlParameter("p_data_fim", Types.VARCHAR));
    declareParameter(new SqlParameter("p_pagina", Types.NUMERIC));
    declareParameter(
        new SqlOutParameter(
            "p_lista_retorno",
            OracleTypes.CURSOR,
            new BeanPropertyRowMapper<>(ResultSetPckCompanieConOutput.class)));
    compile();
  }

  public Map<String, Object> executa(PckCompanieConInput pckCompanieConInput) {

    HashMap<String, Object> input = new HashMap<>();

    input.put("p_nome", pckCompanieConInput.getNome());
    input.put("p_cnpj", pckCompanieConInput.getCnpj());
    input.put("p_registro_estadual", pckCompanieConInput.getRegistroEstadual());
    input.put("p_data_inicio", pckCompanieConInput.getDataInicial());
    input.put("p_data_fim", pckCompanieConInput.getDataFinal());
    input.put("p_pagina", pckCompanieConInput.getPagina());
    return execute(input);
  }
}
