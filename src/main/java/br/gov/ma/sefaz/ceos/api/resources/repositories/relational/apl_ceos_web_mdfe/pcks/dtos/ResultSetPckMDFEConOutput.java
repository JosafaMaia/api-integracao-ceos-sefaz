package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_mdfe.pcks.dtos;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetPckMDFEConOutput {
  private String chaveAcesso;
  private Long numero;
  private Integer serie;
  private LocalDate dataEmissao;
  private String razaoSocialEmissor;
  private String documentoEmissor;
  private String municipioEmissor;
  private String ip;
  private Integer porta;
}
