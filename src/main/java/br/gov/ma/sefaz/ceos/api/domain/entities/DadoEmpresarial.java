package br.gov.ma.sefaz.ceos.api.domain.entities;

import br.gov.ma.sefaz.ceos.api.domain.entities.enums.TipoEmpresa;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Builder;

@Builder
public record DadoEmpresarial(
    LocalDate dataAtualizacao,
    String nome,
    String cnpj,
    String municipio,
    String uf,
    String nomeFantasia,
    LocalDate dataCadastro,
    String registroEstadual,
    TipoEmpresa tipoEmpresa,
    BigDecimal capitalSocial) {}
