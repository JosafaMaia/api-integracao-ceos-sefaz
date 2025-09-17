package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks;

import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetAddress;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetContact;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetOrigin;
import br.gov.ma.sefaz.ceos.api.resources.dto.ResultSetVehicle;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.PckEmpresaDetInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.ResultSetDadoEmpresarial;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.hibernate.dialect.OracleTypes;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.StoredProcedure;

public class PckEmpresaDet extends StoredProcedure {
  public PckEmpresaDet(final JdbcTemplate jdbcTemplate) {
    super(jdbcTemplate, "pck_empresa_det.executa");
    declareParameter(new SqlParameter("p_cnpj", Types.VARCHAR));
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
            new BeanPropertyRowMapper<>(ResultSetDadoEmpresarial.class)));
    declareParameter(
        new SqlOutParameter(
            "p_lista_origens",
            OracleTypes.CURSOR,
            new BeanPropertyRowMapper<>(ResultSetOrigin.class)));
    declareParameter(new SqlOutParameter("p_cod_retorno", Types.VARCHAR));
    declareParameter(new SqlOutParameter("p_erro", Types.VARCHAR));
    compile();
  }

  public Map<String, Object> executa(PckEmpresaDetInput pckEmpresaDetInput) {
    HashMap<String, Object> input = new HashMap<>();

    input.put("p_cnpj", pckEmpresaDetInput.cnpj());

    return execute(input);
  }
}
