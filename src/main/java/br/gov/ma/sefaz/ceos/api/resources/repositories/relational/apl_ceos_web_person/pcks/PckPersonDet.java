package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos.*;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.hibernate.dialect.OracleTypes;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.StoredProcedure;

public class PckPersonDet extends StoredProcedure {
  public PckPersonDet(final JdbcTemplate jdbcTemplate) {
    super(jdbcTemplate, "pck_persons_det.executa");
    declareParameter(new SqlParameter("p_cpf", Types.VARCHAR));
    declareParameter(
        new SqlOutParameter(
            "p_lista_enderecos",
            OracleTypes.CURSOR,
            new BeanPropertyRowMapper<>(ResultSetAddress.class)));
    declareParameter(
        new SqlOutParameter(
            "p_lista_contatos",
            OracleTypes.CURSOR,
            new BeanPropertyRowMapper<>(ResultSetContact.class)));
    declareParameter(
        new SqlOutParameter(
            "p_lista_veiculos",
            OracleTypes.CURSOR,
            new BeanPropertyRowMapper<>(ResultSetVehicle.class)));
    declareParameter(
        new SqlOutParameter(
            "p_lista_retorno",
            OracleTypes.CURSOR,
            new BeanPropertyRowMapper<>(ResultSetPersonIntegrated.class)));
    declareParameter(
        new SqlOutParameter(
            "p_lista_origens",
            OracleTypes.CURSOR,
            new BeanPropertyRowMapper<>(ResultSetOrigin.class)));
    declareParameter(new SqlOutParameter("p_cod_retorno", Types.VARCHAR));
    declareParameter(new SqlOutParameter("p_erro", Types.VARCHAR));
    compile();
  }

  public Map<String, Object> executa(PckPersonDetInput pckPersonDetInput) {
    HashMap<String, Object> input = new HashMap<>();

    input.put("p_cpf", pckPersonDetInput.getCpf());
    input.put("p_lista_enderecos", new BeanPropertyRowMapper<>(ResultSetAddress.class));
    input.put("p_lista_veiculos", new BeanPropertyRowMapper<>(ResultSetVehicle.class));
    input.put("p_lista_contatos", new BeanPropertyRowMapper<>(ResultSetContact.class));
    input.put("p_lista_retorno", new BeanPropertyRowMapper<>(ResultSetPersonIntegrated.class));
    input.put("p_lista_origens", new BeanPropertyRowMapper<>(ResultSetOrigin.class));
    input.put("p_cod_retorno", new BeanPropertyRowMapper<>(String.class));
    input.put("p_erro", new BeanPropertyRowMapper<>(String.class));

    return execute(input);
  }
}
