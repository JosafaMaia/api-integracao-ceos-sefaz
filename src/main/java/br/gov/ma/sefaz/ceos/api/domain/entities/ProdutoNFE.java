package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.math.BigDecimal;

public record ProdutoNFE(
    Integer numero,
    String codigo,
    String descricao,
    String ncm,
    Integer cfop,
    String unidadeMedida,
    BigDecimal quantidade,
    BigDecimal valorTotal) {}
