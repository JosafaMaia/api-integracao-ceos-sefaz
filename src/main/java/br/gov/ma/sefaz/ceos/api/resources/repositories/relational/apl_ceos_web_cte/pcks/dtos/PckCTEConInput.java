package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_cte.pcks.dtos;

import java.time.LocalDate;

public record PckCTEConInput(
    String chaveAcesso,
    LocalDate dataInicial,
    LocalDate dataFinal,
    String documentoEmissor,
    String documentoDestinatario,
    String ip,
    Integer porta,
    Integer pagina) {}
