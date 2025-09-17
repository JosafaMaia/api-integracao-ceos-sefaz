package br.gov.ma.sefaz.ceos.api.domain.entities.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.Getter;

@Getter
public enum TipoEmpresa {
  MATRIZ(1),
  FILIAL(2);

  private final int codigo;

  TipoEmpresa(int codigo) {
    this.codigo = codigo;
  }

  /**
   * Converte um código numérico para o tipo de empresa correspondente.
   *
   * @param codigo O código a ser convertido (2 para FILIAL, qualquer outro para MATRIZ).
   * @return O enum {@link TipoEmpresa} correspondente, ou null se o código for nulo.
   */
  @JsonCreator
  public static TipoEmpresa fromCodigo(Integer codigo) {
    if (codigo == null) {
      return null;
    }
    return codigo == 2 ? FILIAL : MATRIZ;
  }
}
