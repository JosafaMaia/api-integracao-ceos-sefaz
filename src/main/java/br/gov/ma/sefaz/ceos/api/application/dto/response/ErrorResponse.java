package br.gov.ma.sefaz.ceos.api.application.dto.response;


import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO padrão para representar respostas de erro da API.
 * Utilizado para fornecer um formato consistente para erros de cliente (4xx) e de servidor (5xx).
 */
@Schema(
        name = "ErrorResponse",
        description = "Estrutura padrão para respostas de erro da API."
)
public record ErrorResponse(

        @Schema(description = "Código de erro interno da aplicação.", example = "4001")
        int code,

        @Schema(description = "Mensagem curta e legível sobre o erro.", example = "Erro de Validação")
        String message,

        @Schema(description = "Descrição detalhada do que causou o erro.", example = "O campo 'startDate' é obrigatório.")
        String description
) {
}