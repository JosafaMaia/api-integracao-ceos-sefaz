package br.gov.ma.sefaz.ceos.api.application.exceptions;

import br.gov.ma.sefaz.ceos.api.application.dto.response.ErrorResponse;
import br.gov.ma.sefaz.ceos.api.domain.exceptions.FiltroInvalidoException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Objects;

/**
 * Centraliza o tratamento de exceções para toda a aplicação.
 * Captura exceções específicas e as converte em uma resposta de erro padronizada (ErrorResponse).
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Trata exceções de negócio relacionadas a filtros de busca inválidos.
     * Retorna uma resposta HTTP 400 (Bad Request).
     */
    @ExceptionHandler(FiltroInvalidoException.class)
    public ResponseEntity<ErrorResponse> handleFiltroInvalido(FiltroInvalidoException ex) {
        var errorResponse = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Critério de Busca Inválido",
                ex.getMessage()
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    /**
     * Trata erros de validação acionados pela anotação @Valid.
     * Captura a exceção e formata uma resposta clara com os campos que falharam.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex) {

        String errorMessage = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .filter(Objects::nonNull) // Adicionado para remover mensagens nulas e resolver o warning
                .findFirst()
                .orElse("Erro de validação não especificado.");

        var errorResponse = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Erro de Validação",
                errorMessage
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    /**
     * Um handler genérico para outras exceções inesperadas (Erros 500).
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        var errorResponse = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Erro Interno do Servidor",
                "Ocorreu um erro inesperado. Por favor, tente novamente mais tarde."
        );
        // Loga a exceção completa no servidor para facilitar a depuração,
        // sem expor detalhes sensíveis para o cliente.
        log.error("Exceção não tratada capturada: ", ex);

        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}