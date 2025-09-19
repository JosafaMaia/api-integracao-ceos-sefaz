package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetPckEnderecoEmpresaConOutPut {
  private String cnpj;
  private String razaoSocial;
  private int registroEstadual;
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
