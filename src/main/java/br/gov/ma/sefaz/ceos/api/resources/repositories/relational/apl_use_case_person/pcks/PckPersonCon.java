package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.PckPersonConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_use_case_person.pcks.dtos.ResultSetPckPersonCon;
import org.hibernate.dialect.OracleTypes;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.StoredProcedure;

import java.sql.Types;
import java.util.HashMap;
import java.util.Map;

public class PckPersonCon extends StoredProcedure {
    public PckPersonCon(final JdbcTemplate jdbcTemplate) {
        super(jdbcTemplate, "pck_persons_con.executa");
        declareParameter(new SqlParameter("p_cpf", Types.VARCHAR));
        declareParameter(new SqlParameter("p_nome", Types.VARCHAR));
        declareParameter(new SqlParameter("p_rg", Types.VARCHAR));
        declareParameter(new SqlParameter("p_data_inicio", Types.VARCHAR));
        declareParameter(new SqlParameter("p_data_fim", Types.VARCHAR));
        declareParameter(new SqlParameter("p_page", Types.NUMERIC));
        declareParameter(new SqlOutParameter("p_lista_retorno", OracleTypes.CURSOR, new BeanPropertyRowMapper<>(ResultSetPckPersonCon.class)));
        compile();
    }

    public Map<String, Object> executa(PckPersonConInput pckPersonConInput) {

        HashMap<String, Object> input = new HashMap<>();

        input.put("p_cpf", pckPersonConInput.getCpf());
        input.put("p_nome", pckPersonConInput.getName());
        input.put("p_rg", pckPersonConInput.getRg());
        input.put("p_data_inicio", pckPersonConInput.getStartDate());
        input.put("p_data_fim", pckPersonConInput.getEndDate());
        input.put("p_page", pckPersonConInput.getPage());
        input.put("p_lista_retorno", new BeanPropertyRowMapper<>(ResultSetPckPersonCon.class));

        return execute(input);
    }
}
