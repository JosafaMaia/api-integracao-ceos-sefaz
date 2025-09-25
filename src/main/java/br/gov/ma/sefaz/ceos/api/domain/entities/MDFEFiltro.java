package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.time.LocalDate;
import lombok.Builder;

@Builder
public record MDFEFiltro(
    String chaveAcesso,
    LocalDate dataInicial,
    LocalDate dataFinal,
    String documentoEmissor,
    String documentoDestinatario,
    Integer pagina,
    String ip,
    Integer porta) {}
