package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_institutions.pcks.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetPckInstitutionsConOutput {
  private String nome;
  private String cnpj;
  private String municipio;
  private String uf;
  private String origem;
  private Integer codigoNaturezaJuridica;
}
