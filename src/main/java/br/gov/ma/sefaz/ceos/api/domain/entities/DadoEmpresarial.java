package br.gov.ma.sefaz.ceos.api.domain.entities;

import br.gov.ma.sefaz.ceos.api.domain.entities.enums.TipoEmpresa;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Builder;

@Builder
public record DadoEmpresarial(
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd") LocalDate dataAtualizacao,
    String nome,
    String cnpj,
    String municipio,
    String uf,
    String nomeFantasia,
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd") LocalDate dataCadastro,
    String registroEstadual,
    TipoEmpresa tipoEmpresa,
    BigDecimal capitalSocial) {}
