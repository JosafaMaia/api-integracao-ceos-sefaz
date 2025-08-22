package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

/**
 * DTO que encapsula os parâmetros de entrada para a consulta de pessoas
 * na package Oracle.
 */
@Getter
@Builder
public class PckPersonConInput {
    private String cpf;
    private String name;
    private String rg;
    private LocalDate startDate;
    private LocalDate endDate;
    private int page;
}
