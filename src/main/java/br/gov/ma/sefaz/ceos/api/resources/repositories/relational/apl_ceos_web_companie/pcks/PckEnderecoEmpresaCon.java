package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.PckEnderecoEmpresaConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.ResultSetPckEnderecoEmpresaConOutPut;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.hibernate.dialect.OracleTypes;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.StoredProcedure;

public class PckEnderecoEmpresaCon extends StoredProcedure {
  public PckEnderecoEmpresaCon(final JdbcTemplate jdbcTemplate) {
    super(jdbcTemplate, "pck_addresses_companies_con.executa");
    declareParameter(new SqlParameter("p_logradouro", Types.VARCHAR));
    declareParameter(new SqlParameter("p_numero", Types.VARCHAR));
    declareParameter(new SqlParameter("p_bairro", Types.VARCHAR));
    declareParameter(new SqlParameter("p_municipio", Types.VARCHAR));
    declareParameter(new SqlParameter("p_uf", Types.VARCHAR));
    declareParameter(new SqlParameter("p_cep", Types.VARCHAR));
    declareParameter(new SqlParameter("p_data_inicio", Types.VARCHAR));
    declareParameter(new SqlParameter("p_data_fim", Types.VARCHAR));
    declareParameter(new SqlParameter("p_pagina", Types.NUMERIC));

    declareParameter(
        new SqlOutParameter(
            "p_lista_retorno",
            OracleTypes.CURSOR,
            new BeanPropertyRowMapper<>(ResultSetPckEnderecoEmpresaConOutPut.class)));
    declareParameter(new SqlOutParameter("p_cod_retorno", Types.VARCHAR));
    declareParameter(new SqlOutParameter("p_erro", Types.VARCHAR));

    compile();
  }

  public Map<String, Object> executa(PckEnderecoEmpresaConInput pckEnderecoEmpresaConInput) {

    HashMap<String, Object> input = new HashMap<>();

    input.put("p_logradouro", pckEnderecoEmpresaConInput.logradouro());
    input.put("p_numero", pckEnderecoEmpresaConInput.numero());
    input.put("p_bairro", pckEnderecoEmpresaConInput.bairro());
    input.put("p_municipio", pckEnderecoEmpresaConInput.municipio());
    input.put("p_uf", pckEnderecoEmpresaConInput.uf());
    input.put("p_cep", pckEnderecoEmpresaConInput.cep());
    input.put("p_data_inicio", pckEnderecoEmpresaConInput.dataInicial());
    input.put("p_data_fim", pckEnderecoEmpresaConInput.dataFinal());
    input.put("p_pagina", pckEnderecoEmpresaConInput.pagina());

    return execute(input);
  }
}
