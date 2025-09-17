package br.gov.ma.sefaz.ceos.api.resources.repositories.relational.apl_ceos_web_companie.pcks.dtos;

import br.gov.ma.sefaz.ceos.api.domain.entities.enums.TipoEmpresa;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResultSetDadoEmpresarial {
  LocalDate dataAtualizacao;
  String nome;
  String cnpj;
  String municipio;
  String uf;
  String nomeFantasia;
  LocalDate dataCadastro;
  String registroEstadual;
  TipoEmpresa tipoEmpresa;
  BigDecimal capitalSocial;
}
