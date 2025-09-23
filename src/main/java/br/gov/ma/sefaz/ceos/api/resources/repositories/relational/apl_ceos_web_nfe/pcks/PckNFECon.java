package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks;

import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos.PckNFEConInput;
import br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos.ResultSetPckNFEConOutput;
import java.sql.Types;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import org.hibernate.dialect.OracleTypes;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.StoredProcedure;

public class PckNFECon extends StoredProcedure {
  private static final DateTimeFormatter DD_MM_YYYY = DateTimeFormatter.ofPattern("dd/MM/yyyy");

  public PckNFECon(final JdbcTemplate jdbcTemplate) {
    super(jdbcTemplate, "pck_nfes_con.executa");
    declareParameter(new SqlParameter("p_chave_acesso", Types.VARCHAR));
    declareParameter(new SqlParameter("p_data_inicio", Types.VARCHAR));
    declareParameter(new SqlParameter("p_data_fim", Types.VARCHAR));
    declareParameter(new SqlParameter("p_doc_emissor", Types.VARCHAR));
    declareParameter(new SqlParameter("p_doc_destinatario", Types.VARCHAR));
    declareParameter(new SqlParameter("p_ip", Types.VARCHAR));
    declareParameter(new SqlParameter("p_porta", Types.NUMERIC));
    declareParameter(new SqlParameter("p_pagina", Types.NUMERIC));

    declareParameter(
        new SqlOutParameter(
            "p_lista_retorno",
            OracleTypes.CURSOR,
            new BeanPropertyRowMapper<>(ResultSetPckNFEConOutput.class)));
    declareParameter(new SqlOutParameter("p_cod_retorno", Types.VARCHAR));
    declareParameter(new SqlOutParameter("p_erro", Types.VARCHAR));

    compile();
  }

  public Map<String, Object> executa(PckNFEConInput input) {

    HashMap<String, Object> in = new HashMap<>();

    in.put("p_chave_acesso", input.chaveAcesso());

    // Formata datas como DD/MM/YYYY conforme exigido pela stored procedure
    in.put("p_data_inicio", formatarData(input.dataInicial()));
    in.put("p_data_fim", formatarData(input.dataFinal()));

    in.put("p_doc_emissor", input.documentoEmissor());
    in.put("p_doc_destinatario", input.documentoDestinatario());
    in.put("p_ip", input.ip());
    in.put("p_porta", input.porta());
    in.put("p_pagina", input.pagina());

    return execute(in);
  }

  private static String formatarData(LocalDate data) {
    return data == null ? null : data.format(DD_MM_YYYY);
  }
}
