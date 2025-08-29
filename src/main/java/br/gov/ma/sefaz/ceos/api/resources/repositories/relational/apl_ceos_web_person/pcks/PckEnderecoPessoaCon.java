package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.PckEnderecoPessoaConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.ResultSetPckEnderecoPessoaConOutPut;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.hibernate.dialect.OracleTypes;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.StoredProcedure;

public class PckEnderecoPessoaCon extends StoredProcedure {
  public PckEnderecoPessoaCon(final JdbcTemplate jdbcTemplate) {
    super(jdbcTemplate, "pck_addresses_persons_con.executa");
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
            new BeanPropertyRowMapper<>(ResultSetPckEnderecoPessoaConOutPut.class)));
    declareParameter(new SqlOutParameter("p_cod_retorno", Types.VARCHAR));
    declareParameter(new SqlOutParameter("p_erro", Types.VARCHAR));

    compile();
  }

  public Map<String, Object> executa(PckEnderecoPessoaConInput pckEnderecoPessoaConInput) {

    HashMap<String, Object> input = new HashMap<>();

    input.put("p_logradouro", pckEnderecoPessoaConInput.logradouro());
    input.put("p_numero", pckEnderecoPessoaConInput.numero());
    input.put("p_bairro", pckEnderecoPessoaConInput.bairro());
    input.put("p_municipio", pckEnderecoPessoaConInput.municipio());
    input.put("p_uf", pckEnderecoPessoaConInput.uf());
    input.put("p_cep", pckEnderecoPessoaConInput.cep());
    input.put("p_data_inicio", pckEnderecoPessoaConInput.dataInicial());
    input.put("p_data_fim", pckEnderecoPessoaConInput.dataFinal());
    input.put("p_pagina", pckEnderecoPessoaConInput.pagina());

    return execute(input);
  }
}
