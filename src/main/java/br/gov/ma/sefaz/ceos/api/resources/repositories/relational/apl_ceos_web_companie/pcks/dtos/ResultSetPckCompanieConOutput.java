package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetPckCompanieConOutput {
  private String nome;
  private String cnpj;
  private String municipio;
  private String uf;
  private String nomeFantasia;
  private String dataCadastro;
  private String origem;
}
