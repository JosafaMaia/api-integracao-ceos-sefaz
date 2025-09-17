package br.gov.ma.sefaz.ceos.api.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

public record DadoEmpresarialResponse(
    @JsonProperty("updated_at") String dataAtualizacao,
    @JsonProperty("name") String nome,
    @JsonProperty("cnpj") String cnpj,
    @JsonProperty("municipality") String municipio,
    String uf,
    @JsonProperty("fantasy_name") String nomeFantasia,
    @JsonProperty("start_date") String dataCadastro,
    @JsonProperty("state_registration") Integer registroEstadual,
    @JsonProperty("establishment_type") String tipoEmpresa,
    @JsonProperty("type") String tipoCadastro,
    @JsonProperty("social_capital") BigDecimal capitalSocial) {}
