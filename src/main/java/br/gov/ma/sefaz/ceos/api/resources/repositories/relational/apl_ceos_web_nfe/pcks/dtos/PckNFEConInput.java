package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos;

import java.time.LocalDate;

public record PckNFEConInput(
    String chaveAcesso,
    LocalDate dataInicial,
    LocalDate dataFinal,
    String documentoEmissor,
    String documentoDestinatario,
    Integer pagina,
    String ip,
    Integer porta) {}
