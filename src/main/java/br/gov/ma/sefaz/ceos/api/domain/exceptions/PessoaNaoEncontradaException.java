package br.gov.ma.sefaz.ceos.api.domain.exceptions;

public class PessoaNaoEncontradaException extends RuntimeException {
  public PessoaNaoEncontradaException(String message) {
    super(message);
  }
}
