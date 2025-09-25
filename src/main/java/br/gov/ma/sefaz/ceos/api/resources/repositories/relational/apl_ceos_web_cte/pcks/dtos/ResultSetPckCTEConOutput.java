package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_cte.pcks.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetPckCTEConOutput {
  private String chaveAcesso;
  private Long numero;
  private LocalDate dataEmissao;
  private String razaoSocialEmissor;
  private String documentoEmissor;
  private String municipioEmissor;
  private String ufEmissor;
  private String naturezaOperacao;
  private BigDecimal valorTotal;
  private String razaoSocialDestinatario;
  private String documentoDestinatario;
  private String municipioDestinatario;
  private String ufDestinatario;
  private String ip;
  private Integer porta;
}
