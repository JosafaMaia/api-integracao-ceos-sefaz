package br.gov.ma.sefaz.ceos.api.domain.exceptions;

/**
 * Exceção de negócio lançada quando os critérios de filtro para uma busca de pessoa são inválidos.
 * Por exemplo, quando nenhum dos filtros obrigatórios (CPF, Nome ou RG) é fornecido.
 */
public class FiltroInvalidoException extends RuntimeException {

    public FiltroInvalidoException(String message) {
        super(message);
    }
}
