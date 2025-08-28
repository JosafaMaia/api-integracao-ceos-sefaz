package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetPckCompanieConOutput {
	private String name;
	private String cnpj;
    private String municipality;
    private String uf;
    private String fantasyName;
    private String startDate;
    private String origin;
}
