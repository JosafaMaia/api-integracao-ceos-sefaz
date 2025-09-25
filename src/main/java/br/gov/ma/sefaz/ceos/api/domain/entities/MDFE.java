package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.time.LocalDate;
import lombok.Builder;

@Builder
public record MDFE(
    String chaveAcesso,
    Long numero,
    Integer serie,
    LocalDate dataEmissao,
    String razaoSocialEmissor,
    String documentoEmissor,
    String municipioEmissor,
    String ip,
    Integer porta) {}
