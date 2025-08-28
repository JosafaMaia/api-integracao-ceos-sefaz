package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks;

import java.sql.Types;
import java.util.HashMap;
import java.util.Map;

import org.hibernate.dialect.OracleTypes;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.StoredProcedure;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos.ResultSetPckCompanieConOutput;

public class PckCompanieCon extends StoredProcedure {

	public PckCompanieCon(final JdbcTemplate jdbcTemplate) {
        super(jdbcTemplate, "pck_companie_con.executa");
        declareParameter(new SqlParameter("p_nome", Types.VARCHAR));
        declareParameter(new SqlParameter("p_cnpj", Types.VARCHAR));
        declareParameter(new SqlParameter("p_state_registration", Types.VARCHAR));
        declareParameter(new SqlParameter("p_data_inicio", Types.VARCHAR));
        declareParameter(new SqlParameter("p_data_fim", Types.VARCHAR));
        declareParameter(new SqlParameter("p_page", Types.NUMERIC));
        declareParameter(new SqlOutParameter("p_lista_retorno", OracleTypes.CURSOR, new BeanPropertyRowMapper<>(ResultSetPckCompanieConOutput.class)));
        compile();
    }
	
	public Map<String, Object> executa(PckCompanieConInput pckCompanieConInput) {

        HashMap<String, Object> input = new HashMap<>();

        input.put("p_nome", pckCompanieConInput.getName());
        input.put("p_cnpj", pckCompanieConInput.getCnpj());
        input.put("p_state_registration", pckCompanieConInput.getStateRegistration());
        input.put("p_data_inicio", pckCompanieConInput.getStartDate());
        input.put("p_data_fim", pckCompanieConInput.getEndDate());
        input.put("p_page", pckCompanieConInput.getPage());
        return execute(input);
    }
	
}
