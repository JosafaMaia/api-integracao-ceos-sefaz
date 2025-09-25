package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Builder;

@Builder
public record CTE(
    String chaveAcesso,
    Long numero,
    LocalDate dataEmissao,
    String razaoSocialEmissor,
    String documentoEmissor,
    String municipioEmissor,
    String ufEmissor,
    String naturezaOperacao,
    BigDecimal valorTotal,
    String razaoSocialDestinatario,
    String documentoDestinatario,
    String municipioDestinatario,
    String ufDestinatario,
    String ip,
    Integer porta) {}
