package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks;

import java.time.LocalDate;

import lombok.Builder;
import lombok.Getter;

/**
 * DTO que encapsula os parâmetros de entrada para a consulta de empresas
 * na package Oracle.
 */
@Getter
@Builder
public class PckCompanieConInput {
    private String name;
    private String cnpj;
    private String stateRegistration;
    private LocalDate startDate;
    private LocalDate endDate;
    private int page;
}
