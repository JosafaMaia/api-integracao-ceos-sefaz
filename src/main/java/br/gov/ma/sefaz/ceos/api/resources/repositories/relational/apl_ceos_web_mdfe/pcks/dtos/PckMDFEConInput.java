package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_mdfe.pcks.dtos;

import java.time.LocalDate;
import lombok.Builder;

@Builder
public record PckMDFEConInput(
    String chaveAcesso,
    LocalDate dataInicial,
    LocalDate dataFinal,
    String documentoEmissor,
    String documentoDestinatario,
    String ip,
    Integer porta,
    Integer pagina) {}
