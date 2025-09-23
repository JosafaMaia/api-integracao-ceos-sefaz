package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_nfe.pcks.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetPckNFEConOutput {
  private String chaveAcesso;
  private Long numero;
  private String serie;
  private LocalDate dataEmissao;
  private String razaoSocialEmissor;
  private String documentoEmissor;
  private String municipioEmissor;
  private String ufEmissor;
  private Integer tipoOperacao;
  private String naturezaOperacao;
  private BigDecimal valorTotal;
  private String razaoSocialDestinatario;
  private String documentoDestinatario;
  private String municipioDestinatario;
  private String ufDestinatario;
  private String ip;
  private Integer porta;
}
