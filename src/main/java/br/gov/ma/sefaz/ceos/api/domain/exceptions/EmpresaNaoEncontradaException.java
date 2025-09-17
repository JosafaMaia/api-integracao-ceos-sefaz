package br.gov.ma.sefaz.ceos.api.domain.exceptions;

public class EmpresaNaoEncontradaException extends RuntimeException {
  public EmpresaNaoEncontradaException(String message) {
    super(message);
  }
}
