package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO que representa a estrutura de dados retornada pela consulta de pessoas
 * na package Oracle.
 */
@Getter
@Setter
public class ResultSetPckPersonConOutput {
    private String cpf;
    private String name;
    private String rg;
    private String birthDate;
    private String municipality;
    private String uf;
    private String origin;
}
