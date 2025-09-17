package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO que representa a estrutura de dados retornada pela consulta de empresas na package Oracle.
 */
@Getter
@Setter
public class ResultSetPckCompanyContactCon {

  private String razaoSocial;
  private String cnpj;
  private String municipio;
  private String uf;
  private String email;
  private String telefone;
  private String origem;
}
