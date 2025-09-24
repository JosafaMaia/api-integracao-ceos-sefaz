package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetPckNFEProdutosOutput {
  private Integer numero;
  private String codigo;
  private String descricao;
  private String ncm;
  private Integer cfop;
  private String unidadeMedida;
  private BigDecimal quantidade;
  private BigDecimal valorTotal;
}
