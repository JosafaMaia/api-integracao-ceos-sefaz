package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Builder;

@Builder
public record NFE(
    String chaveAcesso,
    Long numero,
    String serie,
    LocalDate dataEmissao,
    String razaoSocialEmissor,
    String documentoEmissor,
    String municipioEmissor,
    String ufEmissor,
    Integer tipoOperacao,
    String naturezaOperacao,
    BigDecimal valorTotal,
    String razaoSocialDestinatario,
    String documentoDestinatario,
    String municipioDestinatario,
    String ufDestinatario,
    String ip,
    Integer porta) {}
