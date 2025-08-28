package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_person.pcks.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetPckEnderecoPessoaConOutPut {
  private String cpf;
  private String nome;
  private String logradouro;
  private String numero;
  private String bairro;
  private String complemento;
  private String municipio;
  private String uf;
  private String cep;
  private String origem;
  private String pais;
  private String latitude;
  private String longitude;
}
