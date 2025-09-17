package br.gov.ma.sefaz.ceos.api.domain.entities;

import java.time.LocalDate;
import lombok.Builder;

@Builder
public record EmpresaFiltro(
    String nome,
    String cnpj,
    String registroEstadual,
    LocalDate dataInicial,
    LocalDate dataFinal,
    int pagina) {}
